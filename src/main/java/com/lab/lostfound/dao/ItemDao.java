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

    private static final String SELECT_COLUMNS =
            "id, title, category, type, location, description, contact, publisher, status, "
                    + "DATE_FORMAT(create_time, '%Y-%m-%d %H:%i:%s') AS create_time ";

    private static final String SELECT_ALL =
            "SELECT " + SELECT_COLUMNS + "FROM item ORDER BY id DESC";

    private static final String SELECT_BY_ID =
            "SELECT " + SELECT_COLUMNS + "FROM item WHERE id = ?";

    private static final String SELECT_BY_PUBLISHER =
            "SELECT " + SELECT_COLUMNS + "FROM item WHERE publisher = ? ORDER BY id DESC";

    private static final String INSERT =
            "INSERT INTO item(title, category, type, location, description, contact, publisher, status) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?, 'open')";

    private static final String UPDATE_STATUS =
            "UPDATE item SET status = ? WHERE id = ?";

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

    /**
     * 按标题关键词、类型、分类组合筛选；空条件不参与过滤，全部使用占位符防注入。
     *
     * @param keyword  标题关键词（可空）
     * @param type     类型 lost/found（可空）
     * @param category 分类（可空）
     */
    public List<Item> findByCondition(String keyword, String type, String category) {
        StringBuilder sql = new StringBuilder("SELECT ").append(SELECT_COLUMNS)
                .append("FROM item WHERE 1=1");
        List<String> params = new ArrayList<>();
        if (keyword != null && !keyword.trim().isEmpty()) {
            sql.append(" AND title LIKE ?");
            params.add("%" + keyword.trim() + "%");
        }
        if (type != null && !type.trim().isEmpty()) {
            sql.append(" AND type = ?");
            params.add(type.trim());
        }
        if (category != null && !category.trim().isEmpty()) {
            sql.append(" AND category = ?");
            params.add(category.trim());
        }
        sql.append(" ORDER BY id DESC");

        List<Item> list = new ArrayList<>();
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql.toString())) {
            for (int i = 0; i < params.size(); i++) {
                ps.setString(i + 1, params.get(i));
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRow(rs));
                }
            }
        } catch (SQLException e) {
            throw wrap("条件查询物品列表", e);
        }
        return list;
    }

    public Item findById(Integer itemId) {
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(SELECT_BY_ID)) {
            ps.setInt(1, itemId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }
        } catch (SQLException e) {
            throw wrap("查询物品", e);
        }
        return null;
    }

    public List<Item> findByPublisher(String publisher) {
        List<Item> list = new ArrayList<>();
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(SELECT_BY_PUBLISHER)) {
            ps.setString(1, publisher);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRow(rs));
                }
            }
        } catch (SQLException e) {
            throw wrap("查询我的发布", e);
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
            ps.setString(7, item.getPublisher());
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

    public void updateStatus(Integer itemId, String status) {
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(UPDATE_STATUS)) {
            ps.setString(1, status);
            ps.setInt(2, itemId);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw wrap("更新物品状态", e);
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
        item.setPublisher(rs.getString("publisher"));
        item.setStatus(rs.getString("status"));
        item.setCreateTime(rs.getString("create_time"));
        return item;
    }
}
