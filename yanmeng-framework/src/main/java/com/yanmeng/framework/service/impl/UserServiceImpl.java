package com.yanmeng.framework.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.mybatisflex.core.paginate.Page;
import com.mybatisflex.core.query.QueryWrapper;
import com.yanmeng.common.base.service.RoleBaseService;
import com.yanmeng.common.base.service.UserBaseService;
import com.yanmeng.common.base.service.UserFollowBaseService;
import com.yanmeng.common.base.service.UserRoleBaseService;
import com.yanmeng.common.config.MinioConfiguration;
import com.yanmeng.common.domain.Result;
import com.yanmeng.common.domain.Status;
import com.yanmeng.common.domain.dto.*;
import com.yanmeng.common.domain.entity.TRole;
import com.yanmeng.common.domain.entity.TUser;
import com.yanmeng.common.domain.entity.TUserFollow;
import com.yanmeng.common.domain.entity.TUserRole;
import com.yanmeng.common.exception.GlobalException;
import com.yanmeng.common.utils.ObjectUtils;
import com.yanmeng.common.utils.PasswordUtils;
import com.yanmeng.common.utils.SnowflakeUtils;
import com.yanmeng.framework.mapper.UserMapper;
import com.yanmeng.framework.service.RoleService;
import com.yanmeng.framework.service.SchoolService;
import com.yanmeng.framework.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.time.LocalDateTime;
import java.util.*;

/**
 * 用户表 服务层实现。
 *
 * @author admin
 * @since 2023-12-23
 */
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {


    private final UserBaseService userBaseService;
    private final MinioConfiguration minioConfig;
    private final UserRoleBaseService userRoleBaseService;
    private final RoleBaseService roleBaseService;
    private final SchoolService schoolService;
    private final HttpServletRequest request;
    private final UserFollowBaseService userFollowBaseService;
    private final SnowflakeUtils snowflakeUtils;
    private final MinioConfiguration minioConfiguration;
    private final RoleService roleService;

    @Override
    public void setUserAavtar(TUser user) {
        String avatarUrl = minioConfig.getEndpoint() + "/" + minioConfig.getBucketName() + user.getAvatar();
        user.setAvatar(avatarUrl);
    }

    @Override
    public UserInfo getUserInfo(Long userId) {
        if(null == userId) throw new GlobalException(Status.USERPARAMERROR);
        TUser user = userBaseService.getById(userId);
        if(null == user) throw new GlobalException(Status.USERNOTFOUND);
        String schoolName = schoolService.getSchoolNameByUserId(userId);
        return ObjectUtils.toUserInfo(user, schoolName);
    }

    @Override
    public TUser getUserInfoByUsername(String username) {
        return userBaseService.getOne(new QueryWrapper().eq("username", username));
    }

    @Override
    public List<UserDTO> getUserList() {
        List<TUser> list = userBaseService.list();
        List<UserDTO> userDTOList = new ArrayList<>();
        if(CollectionUtils.isEmpty(list)) return null;
        list.forEach((i) -> {
            TUserRole userRole = userRoleBaseService.getOne(new QueryWrapper().eq("user_id", i.getId()));
            TRole role = roleBaseService.getById(userRole.getRoleId());
            UserDTO userDTO = UserDTO.builder()
                    .id(i.getId())
                    .username(i.getUsername())
                    .nickname(i.getNickname())
                    .sex(i.getSex())
                    .avatar(i.getAvatar())
                    .phone(i.getPhone())
                    .email(i.getEmail())
//                    .status(i.getStatus())
//                    .role(role.getCode())
                    .build();
            userDTOList.add(userDTO);
        });
        return userDTOList;
    }

    @Override
    public void updateUserInfoByUserDTO(UserDTO userDTO) {
        TUser user = TUser.builder()
                .id(userDTO.getId())
                .username(userDTO.getUsername())
                .nickname(userDTO.getNickname())
                .sex(userDTO.getSex())
                .avatar(userDTO.getAvatar())
                .phone(userDTO.getPhone())
                .email(userDTO.getEmail())
//                .status(userDTO.getStatus())
                .build();
        boolean update = userBaseService.updateById(user);
        if(!update) throw new GlobalException(Status.USERINFOUPDATEERROR);
    }

    @Override
    public void saveUserInfo(TUser tUser) {
        boolean save =  userBaseService.save(tUser);
        if(!save) throw new GlobalException(Status.USERALREADYFOUND);
    }

    @Override
    public Map<String, String> getAvatarAndNicknameByUserId(Long userId) {
        TUser user = userBaseService.getById(userId);
        Map<String, String> map = new HashMap<>();
        map.put("avatar", user.getAvatar());
        map.put("nickname", user.getNickname());
        return map;
    }

    @Override
    public Page<User> getUserListOfPage(Integer pageNum, Integer pageSize) {
        Page<TUser> page = userBaseService.page(Page.of(pageNum, pageSize), new QueryWrapper().eq("del_flag", false));
        return toPageUser(page);
    }

    @Override
    public PageList<TUser> getUserListOfPage(Integer pageNum, Integer pageSize, String keywords) {
        Page<TUser> page = userBaseService.page(Page.of(pageNum, pageSize), new QueryWrapper().like("nickname", keywords));
        List<TUser> tUserList = page.getRecords();
        return PageList.<TUser>builder().list(tUserList).total(page.getTotalRow()).build();
    }

    @Override
    @Transactional
    public void updateUserPasswordByUserId(TUser user) {
        user.setPassword(PasswordUtils.encrypt(user.getPassword()));
        user.setSalt(PasswordUtils.getSalt(user.getPassword()));
        try{
            userBaseService.updateById(user);
        }catch (RuntimeException e){
            throw new GlobalException(Status.USERPASSWORDUPDATEERROR);
        }
    }

    @Override
    @Transactional
    public void updateUserSchoolByUserId(Long userId, Long schoolId) {
        schoolService.updateUserSchool(userId, schoolId);
    }

    @Override
    @Transactional
    public void updateUserSexByUserId(UserInfo userInfo) {
        boolean update = userBaseService.updateById(ObjectUtils.toTUser(userInfo));
        if(!update) throw new GlobalException(Status.UPDATEERROR);
    }

    @Override
    @Transactional
    public void updateUserNickNameByUserId(UserInfo userInfo) {
        boolean update = userBaseService.updateById(ObjectUtils.toTUser(userInfo));
        if(!update) throw new GlobalException(Status.UPDATEERROR);
    }

    @Override
    public void updateUserPhoneByUserId(UserInfo userInfo) {
        boolean update = userBaseService.updateById(ObjectUtils.toTUser(userInfo));
        if(!update) throw new GlobalException(Status.UPDATEERROR);
    }

    @Override
    @Transactional()
    public void deleteUserByUserId(Long userId) {
        boolean update = userBaseService.updateById(TUser.builder().id(userId).delFlag(true).build());
        if(!update) throw new GlobalException(Status.DELETEERROR);
    }

    @Override
    public void followUser(Long followee) {
        Long userId = (Long) request.getAttribute("userId");
        if(followee.equals(userId)) throw new GlobalException(Status.USERFOLLOWEMYRROR);
        TUserFollow tUserFollow = TUserFollow.builder().userId(userId).followee(followee).build();
        boolean exists = userFollowBaseService.exists(new QueryWrapper().eq("user_id", userId).eq("followee", followee));
        if(exists){
            throw new GlobalException(Status.USERFOLLOWERROR);
        } else {
            userFollowBaseService.save(tUserFollow);
        }
    }

    @Override
    public List<UserDTO> searchUser(String keyword) {
        List<TUser> username = userBaseService.list(new QueryWrapper().like("username", keyword));
        List<TUser> nickname = userBaseService.list(new QueryWrapper().like("nickname", keyword));
        Set<TUser> set = new HashSet<>();
        set.addAll(username);
        set.addAll(nickname);
        List<TUser> tUsers = new ArrayList<>(set);
        return UserMapper.INSTANCE.toUserDTOList(tUsers);
    }

    @Override
    public UserDTO getUserDTO(Long userId) {
        TUser tUser = userBaseService.getById(userId);
        return UserMapper.INSTANCE.toUserDTO(tUser);
    }

    @Override
    public TUser addUser(UserAddRequest user) {
        TUser temp = getUserInfoByUsername(user.getUsername());
        //检查用户是否存在
        if(!org.springframework.util.ObjectUtils.isEmpty(temp)) throw new GlobalException(Status.USERALREADYFOUND);
        TUser tUser = BeanUtil.copyProperties(user, TUser.class);
        long id = snowflakeUtils.nextId();
        try{
            tUser.setId(id);
            // 设置用户加密后的密码
            tUser.setPassword(PasswordUtils.encrypt(tUser.getPassword()));
            // 设置用户盐值
            tUser.setSalt(PasswordUtils.getSalt(tUser.getPassword()));
            // 设置用户创建时间
            tUser.setCreateTime(LocalDateTime.now());
            // 设置用户默认头像
            tUser.setAvatar(minioConfiguration.getUrl() + "/avatar/psc.jpg");
        } catch (Exception e){
            throw new GlobalException(Status.USERPARAMERROR);
        }
        userBaseService.save(tUser);
        // 设置用户角色为USER
        roleService.setRoleToUser(tUser.getId());
        return tUser;
    }

    @Override
    public Status updateRole(Long userId, String role) {
        if (roleService.updateRole(userId,role)){
            return Status.UPDATESUCCESS;
        } else {
            return Status.UPDATEERROR;
        }
    }

    @Override
    public UserDTO getUserDTOByUserId(Long userId) {
        TUser tUser = userBaseService.getById(userId);
        return UserMapper.INSTANCE.toUserDTO(tUser);
    }

    @Override
    public UserVO getUserVO() {
        Long userId = getUserId();
        TUser tUser = userBaseService.getById(userId);
        return UserMapper.INSTANCE.toUserVO(tUser);
    }

    @Override
    public UserVO getUserVOByUserId(Long userId) {
        TUser tUser = userBaseService.getById(userId);
        return UserMapper.INSTANCE.toUserVO(tUser);
    }

    @Override
    public Long getUserId() {
        return (Long) request.getAttribute("userId");
    }

    public Page<User> toPageUser(Page<TUser> tUserPage){
        if(tUserPage == null) return null;
        Page<User> userPage = new Page<>(tUserPage.getPageNumber(), tUserPage.getPageSize(), tUserPage.getTotalRow());
        List<TUser> records = tUserPage.getRecords();
        if(records == null) return null;
        List<User> userList = new ArrayList<>();
        records.forEach(i -> {
            userList.add(toUser(i));
        });
        userPage.setRecords(userList);
        return userPage;
    }

    public User toUser(TUser tUser){
        return User.builder()
                .id(tUser.getId())
                .username(tUser.getUsername())
                .nickname(tUser.getNickname())
                .sex(tUser.getSex())
                .avatar(tUser.getAvatar())
                .phone(tUser.getPhone())
                .email(tUser.getEmail())
                .status(tUser.getStatus())
                .createTime(tUser.getCreateTime())
                .build();
    }

}
