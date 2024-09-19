package com.yanmeng.framework.service;

import com.mybatisflex.core.paginate.Page;
import com.yanmeng.common.domain.Status;
import com.yanmeng.common.domain.dto.*;
import com.yanmeng.common.domain.entity.TUser;

import java.util.List;
import java.util.Map;

/**
 * 用户表 服务层。
 *
 * @author admin
 * @since 2023-12-23
 */
public interface UserService {
    void setUserAavtar(TUser user);
    UserInfo getUserInfo(Long userId);

    TUser getUserInfoByUsername(String username);

    List<UserDTO> getUserList();

    void updateUserInfoByUserDTO(UserDTO userDTO);

    void saveUserInfo(TUser tUser);

    Map<String, String> getAvatarAndNicknameByUserId(Long userId);

    Page<User> getUserListOfPage(Integer pageNum, Integer pageSize);

    PageList<TUser> getUserListOfPage(Integer pageNum, Integer pageSize, String keywords);

    void updateUserPasswordByUserId(TUser user);

    void updateUserSchoolByUserId(Long userId, Long schoolId);

    void updateUserSexByUserId(UserInfo userInfo);

    void updateUserNickNameByUserId(UserInfo userInfo);

    void updateUserPhoneByUserId(UserInfo userInfo);

    void deleteUserByUserId(Long userId);

    void followUser(Long followee);

    List<UserDTO> searchUser(String keyword);

    UserDTO getUserDTO(Long userId);

    TUser addUser(UserAddRequest userAddRequest);

    Status updateRole(Long userId, String role);

    UserDTO getUserDTOByUserId(Long userId);

    UserVO getUserVO();

    UserVO getUserVOByUserId(Long userId);

    Long getUserId();
}
