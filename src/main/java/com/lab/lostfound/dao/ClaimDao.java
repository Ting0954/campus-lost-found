package com.lab.lostfound.dao;

import com.lab.lostfound.entity.Claim;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 * 认领记录数据访问层：插入、按认领人/物品/发布者查询、更新审核状态。
 */
public class ClaimDao extends BaseDao {

    private static final String INSERT =
            "INSERT INTO claim(item_id, applicant, message, status) VALUES (?, ?, ?, 'pending')";

    private static final String FIND_BY_ID =
            "SELECT c.id, c.item_id, c.applicant, c.message, c.status, DATE_FORMAT(c.create_time, '%Y-%m-%d %H:%i:%s') AS create_time, "
                    + "i.title AS item_title, i.type AS item_type "
                    + "FROM claim c LEFT JOIN item i ON c.item_id = i.id WHERE c.id = ?";

    private static final String FIND_BY_APPLICANT =
            "SELECT c.id, c.item_id, c.applicant, c.message, c.status, DATE_FORMAT(c.create_time, '%Y-%m-%d %H:%i:%s') AS create_time, "
                    + "i.title AS item_title, i.type AS item_type "
                    + "FROM claim c LEFT JOIN item i ON c.item_id = i.id "
                    + "WHERE c.applicant = ? ORDER BY c.id DESC";

    private static final String FIND_PENDING_BY_PUBLISHER =
            "SELECT c.id, c.item_id, c.applicant, c.message, c.status, DATE_FORMAT(c.create_time, '%Y-%m-%d %H:%i:%s') AS create_time, "
                    + "i.title AS item_title, i.type AS item_type "
                    + "FROM claim c JOIN item i ON c.item_id = i.id "
                    + "WHERE i.publisher = ? AND c.status = 'pending' ORDER BY c.id DESC";

    private static final String COUNT_PENDING_BY_ITEM =
            "SELECT COUNT(*) FROM claim WHERE item_id = ? AND status = 'pending'";

    private static final String UPDATE_STATUS =
            "UPDATE claim SET status = ? WHERE id = ?";

    public int insert(Claim claim) {
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(INSERT, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, claim.getItemId());
            ps.setString(2, claim.getApplicant());
            ps.setString(3, claim.getMessage());
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    return keys.getInt(1);
                }
            }
            return -1;
        } catch (SQLException e) {
            throw wrap("提交认领申请", e);
        }
    }

    public Claim findById(Integer claimId) {
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(FIND_BY_ID)) {
            ps.setInt(1, claimId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }
        } catch (SQLException e) {
            throw wrap("查询认领记录", e);
        }
        return null;
    }

    public List<Claim> findByApplicant(String applicant) {
        List<Claim> list = new ArrayList<>();
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(FIND_BY_APPLICANT)) {
            ps.setString(1, applicant);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRow(rs));
                }
            }
        } catch (SQLException e) {
            throw wrap("查询我的认领", e);
        }
        return list;
    }

    public List<Claim> findPendingByPublisher(String publisher) {
        List<Claim> list = new ArrayList<>();
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(FIND_PENDING_BY_PUBLISHER)) {
            ps.setString(1, publisher);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRow(rs));
                }
            }
        } catch (SQLException e) {
            throw wrap("查询待审核认领", e);
        }
        return list;
    }

    public int countPendingByItem(Integer itemId) {
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(COUNT_PENDING_BY_ITEM)) {
            ps.setInt(1, itemId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        } catch (SQLException e) {
            throw wrap("统计待审核申请", e);
        }
        return 0;
    }

    public void updateStatus(Integer claimId, String status) {
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(UPDATE_STATUS)) {
            ps.setString(1, status);
            ps.setInt(2, claimId);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw wrap("更新认领状态", e);
        }
    }

    private Claim mapRow(ResultSet rs) throws SQLException {
        Claim claim = new Claim();
        claim.setId(rs.getInt("id"));
        claim.setItemId(rs.getInt("item_id"));
        claim.setApplicant(rs.getString("applicant"));
        claim.setMessage(rs.getString("message"));
        claim.setStatus(rs.getString("status"));
        claim.setCreateTime(rs.getString("create_time"));
        claim.setItemTitle(rs.getString("item_title"));
        claim.setItemType(rs.getString("item_type"));
        return claim;
    }
}
