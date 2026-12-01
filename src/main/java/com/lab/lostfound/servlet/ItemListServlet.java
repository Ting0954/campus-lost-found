package com.lab.lostfound.servlet;

import com.lab.lostfound.entity.Item;
import com.lab.lostfound.service.ItemService;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * 物品列表：GET /items，查询全部物品并转发到 JSP 渲染。
 */
public class ItemListServlet extends HttpServlet {

    private final ItemService itemService = new ItemService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Item> itemList = itemService.listAll();
        request.setAttribute("itemList", itemList);
        request.getRequestDispatcher("/WEB-INF/jsp/item-list.jsp").forward(request, response);
    }
}
