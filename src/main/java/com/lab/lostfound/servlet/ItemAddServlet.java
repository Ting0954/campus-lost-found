package com.lab.lostfound.servlet;

import com.lab.lostfound.entity.Item;
import com.lab.lostfound.entity.User;
import com.lab.lostfound.exception.BusinessException;
import com.lab.lostfound.service.ItemService;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * 新增物品：GET /items/add 打开表单；POST /items/add 提交。
 * 发布者取当前登录用户；成功后 PRG 重定向到列表；校验失败回显错误与已填内容。
 */
public class ItemAddServlet extends HttpServlet {

    private final ItemService itemService = new ItemService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/WEB-INF/jsp/item-add.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        User loginUser = (User) request.getSession().getAttribute("loginUser");
        if (loginUser == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        Item item = new Item();
        item.setTitle(request.getParameter("title"));
        item.setCategory(request.getParameter("category"));
        item.setType(request.getParameter("type"));
        item.setLocation(request.getParameter("location"));
        item.setDescription(request.getParameter("description"));
        item.setContact(request.getParameter("contact"));
        item.setPublisher(loginUser.getUsername());

        try {
            itemService.add(item);
            response.sendRedirect(request.getContextPath() + "/items?msg=ok");
        } catch (BusinessException e) {
            request.setAttribute("error", e.getMessage());
            request.setAttribute("form", item);
            request.getRequestDispatcher("/WEB-INF/jsp/item-add.jsp").forward(request, response);
        }
    }
}
