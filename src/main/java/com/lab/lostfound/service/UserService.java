package com.lab.lostfound.service;

import com.lab.lostfound.dao.UserDao;
import com.lab.lostfound.entity.User;
import com.lab.lostfound.exception.BusinessException;

/**
 * 用户业务层：登录校验。
 */
public class UserService {

    private final UserDao userDao = new UserDao();

    public User login(String username, String password) {
        String name = username == null ? "" : username.trim();
        String pwd = password == null ? "" : password;
        if (name.isEmpty() || pwd.isEmpty()) {
            throw new BusinessException("账号和密码不能为空");
        }
        User user = userDao.findByUsername(name);
        if (user == null || !pwd.equals(user.getPassword())) {
            throw new BusinessException("账号或密码错误");
        }
        return user;
    }
}
