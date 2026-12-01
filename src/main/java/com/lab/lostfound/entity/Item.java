package com.lab.lostfound.entity;

import java.io.Serializable;

/**
 * 失物招领物品实体（对应数据库表 item）。
 * type：lost=失物（我丢失的），found=招领（我捡到的）；
 * publisher：发布者账号；
 * status：open=待处理，claimed=已认领待审核，done=已完成。
 */
public class Item implements Serializable {

    private static final long serialVersionUID = 1L;

    private Integer id;
    private String title;
    private String category;
    private String type;
    private String location;
    private String description;
    private String contact;
    private String publisher;
    private String status;
    private String createTime;

    public Item() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public String getPublisher() {
        return publisher;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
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
}
