package com.lab.lostfound.constant;

/**
 * 业务常量集中定义：物品类型、物品状态、认领状态、用户角色。
 * 避免 Service / DAO / Servlet 各处散落魔法字符串，便于统一维护。
 */
public final class ItemConstants {

    private ItemConstants() {
    }

    /** 物品类型：失物（我丢失的） */
    public static final String TYPE_LOST = "lost";
    /** 物品类型：招领（我捡到的） */
    public static final String TYPE_FOUND = "found";

    /** 物品状态：待处理 */
    public static final String STATUS_OPEN = "open";
    /** 物品状态：已认领待审核 */
    public static final String STATUS_CLAIMED = "claimed";
    /** 物品状态：已完成 */
    public static final String STATUS_DONE = "done";

    /** 认领状态：待审核 */
    public static final String CLAIM_PENDING = "pending";
    /** 认领状态：已通过 */
    public static final String CLAIM_APPROVED = "approved";
    /** 认领状态：已拒绝 */
    public static final String CLAIM_REJECTED = "rejected";

    /** 用户角色：普通用户 */
    public static final String ROLE_USER = "user";
    /** 用户角色：发布者 / 管理员 */
    public static final String ROLE_ADMIN = "admin";

    /** 允许的物品分类白名单 */
    public static final String[] ALLOWED_CATEGORIES =
            {"证件", "电子", "书籍", "生活用品", "其他"};

    /** 校验分类是否在白名单内。 */
    public static boolean isValidCategory(String category) {
        if (category == null) {
            return false;
        }
        for (String allowed : ALLOWED_CATEGORIES) {
            if (allowed.equals(category)) {
                return true;
            }
        }
        return false;
    }
}
