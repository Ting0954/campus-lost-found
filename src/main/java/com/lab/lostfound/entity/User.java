package com.lab.lostfound.entity;

import java.io.Serializable;

/**
 * 系统用户（登录账号）。
 * role：user=普通用户，admin=发布者/管理员。
 * MVP 阶段密码明文存储，正式项目应做哈希加盐（见实验五审查记录）。
 */
public class User implements Serializable {

    private static final long serialVersionUID = 1L;

    private String username;
    private String password;
    private String nickname;
    private String role;

    public User() {
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getNickname() {
        return nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
}
