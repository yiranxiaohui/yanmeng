package com.yanmeng.framework.service.impl;

import com.mybatisflex.core.paginate.Page;
import com.mybatisflex.core.query.QueryWrapper;
import com.yanmeng.common.base.service.*;
import com.yanmeng.common.config.MinioConfiguration;
import com.yanmeng.common.domain.Status;
import com.yanmeng.common.domain.dto.PageList;
import com.yanmeng.common.domain.dto.User;
import com.yanmeng.common.domain.dto.UserDTO;
import com.yanmeng.common.domain.dto.UserInfo;
import com.yanmeng.common.exception.GlobalException;
import com.yanmeng.common.utils.ObjectUtils;
import com.yanmeng.common.utils.PasswordUtils;
import com.yanmeng.common.domain.entity.TRole;
import com.yanmeng.common.domain.entity.TUser;
import com.yanmeng.framework.service.SchoolService;
import com.yanmeng.framework.service.UserService;
import com.yanmeng.common.domain.entity.TUserRole;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.util.*;
import java.util.stream.Collectors;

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
                    .userId(i.getId())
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
                .id(userDTO.getUserId())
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
    public User getUserById(Long id) {
        TUser tUser = userBaseService.getById(id);
        Set<String> roles = getRoleSet(id);
        return toUser(tUser, roles);
    }

    @Override
    @Transactional
    public void updateUser(User user) {
//        System.out.println("user = " + user);
        TUser tUser = toTUser(user);
        boolean update = userBaseService.updateById(tUser);
        if(!CollectionUtils.isEmpty(user.getRoles())){
            user.getRoles().forEach(i -> {
                TRole tRole = roleBaseService.getOne(new QueryWrapper().eq("name", i));
                if(!userRoleBaseService.exists(new QueryWrapper().eq("user_id", user.getId()).eq("role_id", tRole.getId()))){
                    boolean save = userRoleBaseService.save(TUserRole.builder().userId(user.getId()).roleId(tRole.getId()).build());
                    if(!save) throw new RuntimeException();
                }
            });
        }
        if(!update) throw new RuntimeException();
    }

    public Set<String> getRoleSet(Long userId){
        List<TUserRole> userRoleList = userRoleBaseService.list(new QueryWrapper().eq("user_id", userId));
        if(CollectionUtils.isEmpty(userRoleList)) return null;
        Set<Long> roleIds = userRoleList.stream().map(TUserRole::getRoleId).collect(Collectors.toSet());
        List<TRole> tRoles = roleBaseService.listByIds(roleIds);
        if(CollectionUtils.isEmpty(tRoles)) return null;
        return tRoles.stream().map(TRole::getName).collect(Collectors.toSet());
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

    public TUser toTUser(User user){
        return TUser.builder()
                .id(user.getId())
                .username(user.getUsername())
                .nickname(user.getNickname())
                .sex(user.getSex())
                .phone(user.getPhone())
                .email(user.getEmail())
                .status(user.getStatus())
                .build();
    }

    public User toUser(TUser tUser, Set<String> roles){
        User user = toUser(tUser);
        user.setRoles(roles);
        return user;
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
