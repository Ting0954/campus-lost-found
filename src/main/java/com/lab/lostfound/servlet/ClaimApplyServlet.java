package com.lab.lostfound.servlet;

import com.lab.lostfound.dao.ItemDao;
import com.lab.lostfound.entity.Item;
import com.lab.lostfound.entity.User;
import com.lab.lostfound.exception.BusinessException;
import com.lab.lostfound.service.ClaimService;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * 认领申请：GET /claims/apply?itemId= 打开申请表单；POST /claims/apply 提交。
 */
public class ClaimApplyServlet extends HttpServlet {

    private final ClaimService claimService = new ClaimService();
    private final ItemDao itemDao = new ItemDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Integer itemId = parseItemId(request.getParameter("itemId"));
        Item item = itemId == null ? null : itemDao.findById(itemId);
        if (item == null) {
            request.setAttribute("error", "物品不存在或已被删除");
            request.getRequestDispatcher("/WEB-INF/jsp/claim-apply.jsp").forward(request, response);
            return;
        }
        request.setAttribute("item", item);
        request.getRequestDispatcher("/WEB-INF/jsp/claim-apply.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        User loginUser = (User) request.getSession().getAttribute("loginUser");
        String applicant = loginUser == null ? null : loginUser.getUsername();
        Integer itemId = parseItemId(request.getParameter("itemId"));
        String message = request.getParameter("message");
        try {
            claimService.apply(itemId, applicant, message);
            response.sendRedirect(request.getContextPath() + "/myclaims?msg=ok");
        } catch (BusinessException e) {
            Item item = itemId == null ? null : itemDao.findById(itemId);
            request.setAttribute("item", item);
            request.setAttribute("error", e.getMessage());
            request.setAttribute("message", message);
            request.getRequestDispatcher("/WEB-INF/jsp/claim-apply.jsp").forward(request, response);
        }
    }

    private Integer parseItemId(String raw) {
        try {
            return raw == null || raw.trim().isEmpty() ? null : Integer.valueOf(raw.trim());
        } catch (NumberFormatException e) {
            throw new BusinessException("物品参数错误");
        }
    }
}
