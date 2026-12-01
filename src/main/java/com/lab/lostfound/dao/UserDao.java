package com.lab.lostfound.dao;

import com.lab.lostfound.entity.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * 用户数据访问层：按账号查询登录用户。
 */
public class UserDao extends BaseDao {

    private static final String FIND_BY_USERNAME =
            "SELECT username, password, nickname, role FROM `user` WHERE username = ?";

    public User findByUsername(String username) {
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(FIND_BY_USERNAME)) {
            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    User u = new User();
                    u.setUsername(rs.getString("username"));
                    u.setPassword(rs.getString("password"));
                    u.setNickname(rs.getString("nickname"));
                    u.setRole(rs.getString("role"));
                    return u;
                }
            }
        } catch (SQLException e) {
            throw wrap("查询用户", e);
        }
        return null;
    }
}
