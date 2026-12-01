package com.lab.lostfound.service;

import com.lab.lostfound.constant.ItemConstants;
import com.lab.lostfound.dao.ItemDao;
import com.lab.lostfound.entity.Item;
import com.lab.lostfound.exception.BusinessException;

import java.util.List;

/**
 * 物品业务层：负责参数校验与业务规则，校验失败统一抛 BusinessException。
 */
public class ItemService {

    private final ItemDao itemDao = new ItemDao();

    public List<Item> listAll() {
        return itemDao.findAll();
    }

    /** 按关键词 / 类型 / 分类筛选列表，空条件视为不过滤。 */
    public List<Item> listFiltered(String keyword, String type, String category) {
        return itemDao.findByCondition(
                trim(keyword), trim(type), trim(category));
    }

    public int add(Item item) {
        if (item == null) {
            throw new BusinessException("物品信息不能为空");
        }

        String title = trim(item.getTitle());
        String type = trim(item.getType());
        String location = trim(item.getLocation());
        String contact = trim(item.getContact());

        if (title.isEmpty()) {
            throw new BusinessException("物品名称不能为空");
        }
        if (type.isEmpty()) {
            throw new BusinessException("请选择类型（失物 / 招领）");
        }
        if (!ItemConstants.TYPE_LOST.equals(type) && !ItemConstants.TYPE_FOUND.equals(type)) {
            throw new BusinessException("类型只能是 lost（失物）或 found（招领）");
        }
        if (location.isEmpty()) {
            throw new BusinessException("丢失 / 拾获地点不能为空");
        }
        if (contact.isEmpty()) {
            throw new BusinessException("联系方式不能为空");
        }

        String category = trim(item.getCategory());
        if (category.isEmpty()) {
            category = "其他";
        }
        if (!ItemConstants.isValidCategory(category)) {
            throw new BusinessException("分类只能是：证件 / 电子 / 书籍 / 生活用品 / 其他");
        }
        String description = trim(item.getDescription());

        item.setTitle(title);
        item.setCategory(category);
        item.setType(type);
        item.setLocation(location);
        item.setContact(contact);
        item.setDescription(description.isEmpty() ? null : description);
        item.setStatus(ItemConstants.STATUS_OPEN);

        return itemDao.insert(item);
    }

    private String trim(String value) {
        return value == null ? "" : value.trim();
    }
}
