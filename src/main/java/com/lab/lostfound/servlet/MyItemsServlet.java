package com.lab.lostfound.servlet;

import com.lab.lostfound.entity.User;
import com.lab.lostfound.service.ClaimService;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * 我的发布：GET /myitems，列出当前用户发布的物品与待审核认领申请。
 */
public class MyItemsServlet extends HttpServlet {

    private final ClaimService claimService = new ClaimService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        User loginUser = (User) request.getSession().getAttribute("loginUser");
        String publisher = loginUser == null ? "" : loginUser.getUsername();
        request.setAttribute("itemList", claimService.myItems(publisher));
        request.setAttribute("pendingList", claimService.pendingByPublisher(publisher));
        request.getRequestDispatcher("/WEB-INF/jsp/my-items.jsp").forward(request, response);
    }
}
