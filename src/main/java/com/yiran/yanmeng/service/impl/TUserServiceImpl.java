package com.yiran.yanmeng.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yiran.yanmeng.entity.TUser;
import com.yiran.yanmeng.service.TUserService;
import com.yiran.yanmeng.mapper.TUserMapper;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

/**
* @author admin
* @description 针对表【t_user(用户表)】的数据库操作Service实现
* @createDate 2023-11-28 14:31:07
*/
@Service
@Primary
public class TUserServiceImpl extends ServiceImpl<TUserMapper, TUser>
    implements TUserService{

}




