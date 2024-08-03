package com.yanmeng.framework.service.impl;

import com.yanmeng.common.base.service.UserBaseService;
import com.yanmeng.common.config.MinioConfiguration;
import com.yanmeng.common.domain.Status;
import com.yanmeng.common.domain.entity.TAppVersion;
import com.yanmeng.common.exception.GlobalException;
import com.yanmeng.common.utils.AliOssUtil;
import com.yanmeng.common.utils.MinioUtils;
import com.yanmeng.common.utils.SnowflakeUtils;
import com.yanmeng.framework.service.UploadService;
import com.yanmeng.common.domain.entity.TUser;
import io.minio.ObjectWriteResponse;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.io.IOException;
import java.time.LocalDateTime;

/**
 * DATETIME: 2023/12/23 17:36
 * USER: admin
 **/
@Service
@RequiredArgsConstructor
@Slf4j
public class UploadServiceImpl implements UploadService {
//    @Value("${safety.qiniu.accessKey}")
//    private String accessKey;
//    @Value("${safety.qiniu.secretKey}")
//    private String secretKey;
//    @Value("${safety.qiniu.bucketName}")
//    private String bucketName;
//    @Value("${safety.qiniu.domain}")
//    private String domain;
    private final UserBaseService userBaseService;
    private final MinioUtils minioUtils;
    private final MinioConfiguration minioConfig;
    private final HttpServletRequest request;
    @Resource
    private AliOssUtil aliOSSUtil;
//    @Override
//    public void uploadAvatarByBytes(Long userId, MultipartFile data) {
//        // 文件路径
//        String avatar = "avatar/"+userId;
//        // 创建认证对象
//        Auth auth = Auth.create(accessKey, secretKey);
//        // 获取上传token
//        String upToken = auth.uploadToken(bucketName, avatar);
//        Configuration cfg = new Configuration(Region.huanan());
//        // 指定上传分片版本
//        cfg.resumableUploadAPIVersion = Configuration.ResumableUploadAPIVersion.V2;
//        UploadManager uploadManager = new UploadManager(cfg);
//        try{
//            Response put = uploadManager.put(data.getBytes(), avatar, upToken);
//            // 校验是否上传成功
//            if(!put.isOK()) throw new GlobalException(Status.UPLOADERROR);
//            // 头像地址
//            String avatarUrl = domain + "/" + avatar;
//            // 更新到数据库
////            boolean update = userService.updateById(new UserBO(userId, avatarUrl));
////            if(!update) throw new GlobalException(Status.UPLOADERROR);
//        } catch (IOException e) {
//            throw new GlobalException(Status.UPLOADERROR);
//        }
//    }

    @Override
    public void uploadAvatarByBytes(Long userId, MultipartFile data) {

    }

    @Override
    @Transactional
    public void uploadAvatarByBase64(String avatar) {
        Long userId = (Long) request.getAttribute("userId");
        String str = avatar.substring(avatar.indexOf(",") + 1);
        String avatarUrl = "/avatar/" + userId;
        ObjectWriteResponse response = minioUtils.uploadImage(minioConfig.getBucketName(), str, avatarUrl);
        System.out.println("response = " + response);
        boolean update = userBaseService.updateById(TUser.builder().id(userId).avatar(minioConfig.getEndpoint() +"/"+ minioConfig.getBucketName() + avatarUrl + ".jpg").build());
        if(response == null || !update) throw new GlobalException(Status.UPLOADERROR);
    }

    @Override
    public void uploadAvatar(@RequestParam("avatar") MultipartFile avatar) {
        Long userId = (Long) request.getAttribute("userId");
        //类型
        String contentType = StringUtils.substringAfterLast(avatar.getContentType(), "/");
        String newFileName = "avatar/"+ userId + "." + contentType;
        ObjectWriteResponse response = minioUtils.uploadFile(minioConfig.getBucketName(), avatar, newFileName, avatar.getContentType());
        if(ObjectUtils.isEmpty(response)){
            throw new GlobalException(Status.UPLOADERROR);
        }else{
            TUser tUser = userBaseService.getById(userId);
            tUser.setAvatar(minioConfig.getUrl() +"/"+ newFileName);
            userBaseService.updateById(tUser);
        }
    }

    @Override
    public String uploadFileByOSS(MultipartFile file) {
        try {
            // 当文件为空或者文件里面没有数据的时候
            if(file == null || file.isEmpty()) {
                return null;
            }
            //获取原始文件名
            String originalFilename = file.getOriginalFilename();
            //截取原始文件名的后缀  dfdf.png,df.pdf
            String extension = null;
            if (originalFilename != null) {
                extension = originalFilename.substring(originalFilename.lastIndexOf("."));
            }
            //构造新的文件名
            // String objectName = UUID.randomUUID() + extension;
            String objectName = System.currentTimeMillis()+"*"+originalFilename;

            //文件的请求路径
            String filePath = aliOSSUtil.upload(file.getBytes(), objectName);
            log.info("UPLOAD_SUCCESS" + "{}", filePath);
            return filePath;
        } catch (IOException e) {
            log.error("UPLOAD_FAILED" + "{}", e);
        }
        return null;
    }
}