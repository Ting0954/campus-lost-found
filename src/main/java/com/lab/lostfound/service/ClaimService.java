package com.lab.lostfound.service;

import com.lab.lostfound.constant.ItemConstants;
import com.lab.lostfound.dao.ClaimDao;
import com.lab.lostfound.dao.ItemDao;
import com.lab.lostfound.entity.Claim;
import com.lab.lostfound.entity.Item;
import com.lab.lostfound.exception.BusinessException;

import java.util.List;

/**
 * 认领业务层：负责认领申请与发布者审核的业务规则与状态流转。
 * 规则：
 * 1. 未登录不能申请；
 * 2. 不能认领自己发布的物品；
 * 3. 仅 open 状态可申请，claimed/done 不可重复申请；
 * 4. 同一物品同时最多一条待审核申请；
 * 5. 只能审核自己发布的物品；通过后物品置 done，拒绝后回到 open。
 */
public class ClaimService {

    private final ClaimDao claimDao = new ClaimDao();
    private final ItemDao itemDao = new ItemDao();

    public int apply(Integer itemId, String applicant, String message) {
        if (applicant == null || applicant.trim().isEmpty()) {
            throw new BusinessException("请先登录后再提交认领");
        }
        Item item = itemDao.findById(itemId);
        if (item == null) {
            throw new BusinessException("物品不存在或已被删除");
        }
        if (applicant.equals(item.getPublisher())) {
            throw new BusinessException("不能认领自己发布的物品");
        }
        if (!ItemConstants.STATUS_OPEN.equals(item.getStatus())) {
            throw new BusinessException("该物品已被认领或已完成，无法申请");
        }
        if (claimDao.countPendingByItem(itemId) > 0) {
            throw new BusinessException("已有待审核的认领申请，请等待发布者审核");
        }

        Claim claim = new Claim();
        claim.setItemId(itemId);
        claim.setApplicant(applicant);
        claim.setMessage(message == null ? "" : message.trim());
        int id = claimDao.insert(claim);
        itemDao.updateStatus(itemId, ItemConstants.STATUS_CLAIMED);
        return id;
    }

    public void review(Integer claimId, String reviewer, String decision) {
        Claim claim = claimDao.findById(claimId);
        if (claim == null) {
            throw new BusinessException("认领记录不存在");
        }
        Item item = itemDao.findById(claim.getItemId());
        if (item == null) {
            throw new BusinessException("关联物品不存在");
        }
        if (reviewer == null || !reviewer.equals(item.getPublisher())) {
            throw new BusinessException("无权审核他人发布的物品");
        }
        if (!ItemConstants.CLAIM_PENDING.equals(claim.getStatus())) {
            throw new BusinessException("该申请已处理，不能重复审核");
        }
        if ("approve".equals(decision)) {
            claimDao.updateStatus(claimId, ItemConstants.CLAIM_APPROVED);
            itemDao.updateStatus(item.getId(), ItemConstants.STATUS_DONE);
        } else if ("reject".equals(decision)) {
            claimDao.updateStatus(claimId, ItemConstants.CLAIM_REJECTED);
            itemDao.updateStatus(item.getId(), ItemConstants.STATUS_OPEN);
        } else {
            throw new BusinessException("无效的审核操作");
        }
    }

    public List<Claim> myClaims(String applicant) {
        return claimDao.findByApplicant(applicant);
    }

    public List<Claim> pendingByPublisher(String publisher) {
        return claimDao.findPendingByPublisher(publisher);
    }

    public List<Item> myItems(String publisher) {
        return itemDao.findByPublisher(publisher);
    }
}
