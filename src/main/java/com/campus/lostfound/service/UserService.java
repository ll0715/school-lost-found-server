package com.campus.lostfound.service;
import com.campus.lostfound.entity.User;
import com.baomidou.mybatisplus.extension.service.IService;

public interface UserService extends IService<User> {
    User getOneByUsername(String username);
}