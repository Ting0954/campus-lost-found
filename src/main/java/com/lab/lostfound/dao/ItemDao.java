package com.lab.lostfound.dao;

import com.lab.lostfound.entity.Item;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 * 物品数据访问层：只负责 SQL 与结果集映射，连接与异常包装复用 BaseDao。
 */
public class ItemDao extends BaseDao {

    private static final String SELECT_ALL =
            "SELECT id, title, category, type, location, description, contact, status, "
                    + "DATE_FORMAT(create_time, '%Y-%m-%d %H:%i:%s') AS create_time "
                    + "FROM item ORDER BY id DESC";

    private static final String INSERT =
            "INSERT INTO item(title, category, type, location, description, contact, status) "
                    + "VALUES (?, ?, ?, ?, ?, ?, 'open')";

    public List<Item> findAll() {
        List<Item> list = new ArrayList<>();
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(SELECT_ALL);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        } catch (SQLException e) {
            throw wrap("查询物品列表", e);
        }
        return list;
    }

    public int insert(Item item) {
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(INSERT, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, item.getTitle());
            ps.setString(2, item.getCategory());
            ps.setString(3, item.getType());
            ps.setString(4, item.getLocation());
            ps.setString(5, item.getDescription());
            ps.setString(6, item.getContact());
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    return keys.getInt(1);
                }
            }
            return -1;
        } catch (SQLException e) {
            throw wrap("新增物品", e);
        }
    }

    private Item mapRow(ResultSet rs) throws SQLException {
        Item item = new Item();
        item.setId(rs.getInt("id"));
        item.setTitle(rs.getString("title"));
        item.setCategory(rs.getString("category"));
        item.setType(rs.getString("type"));
        item.setLocation(rs.getString("location"));
        item.setDescription(rs.getString("description"));
        item.setContact(rs.getString("contact"));
        item.setStatus(rs.getString("status"));
        item.setCreateTime(rs.getString("create_time"));
        return item;
    }
}
