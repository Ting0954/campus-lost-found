package com.lab.lostfound.entity;

import java.io.Serializable;

/**
 * 认领记录。
 * status：pending=待审核，approved=已通过，rejected=已拒绝。
 * itemTitle、itemType 为联表带出的展示字段，不对应数据库列。
 */
public class Claim implements Serializable {

    private static final long serialVersionUID = 1L;

    private Integer id;
    private Integer itemId;
    private String applicant;
    private String message;
    private String status;
    private String createTime;
    private String itemTitle;
    private String itemType;

    public Claim() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getItemId() {
        return itemId;
    }

    public void setItemId(Integer itemId) {
        this.itemId = itemId;
    }

    public String getApplicant() {
        return applicant;
    }

    public void setApplicant(String applicant) {
        this.applicant = applicant;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public String getItemTitle() {
        return itemTitle;
    }

    public void setItemTitle(String itemTitle) {
        this.itemTitle = itemTitle;
    }

    public String getItemType() {
        return itemType;
    }

    public void setItemType(String itemType) {
        this.itemType = itemType;
    }
}
