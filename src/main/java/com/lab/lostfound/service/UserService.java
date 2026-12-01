package com.lab.lostfound.service;

import com.lab.lostfound.dao.UserDao;
import com.lab.lostfound.entity.User;
import com.lab.lostfound.exception.BusinessException;
import com.lab.lostfound.util.PasswordUtil;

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
        // 库内保存盐散列，使用 PasswordUtil 常量时间比对，不做明文等值比较
        if (user == null || !PasswordUtil.matches(pwd, user.getPassword())) {
            throw new BusinessException("账号或密码错误");
        }
        return user;
    }
}
