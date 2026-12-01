package com.lab.lostfound.dao;

import com.lab.lostfound.exception.BusinessException;
import com.lab.lostfound.util.DBUtil;

import java.sql.Connection;
import java.sql.SQLException;

/**
 * DAO 基类：抽取获取连接与统一异常包装，子类不再重复样板代码。
 */
public abstract class BaseDao {

    protected Connection getConnection() throws SQLException {
        return DBUtil.getConnection();
    }

    /**
     * 把底层 SQLException 包装为统一的 BusinessException，保留原始异常链。
     */
    protected BusinessException wrap(String action, SQLException e) {
        return new BusinessException(action + "失败：" + e.getMessage(), e);
    }
}
