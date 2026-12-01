package com.lab.lostfound.servlet;

import com.lab.lostfound.entity.User;
import com.lab.lostfound.service.ClaimService;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * 我的认领：GET /myclaims，查看当前登录用户提交的认领记录。
 */
public class MyClaimsServlet extends HttpServlet {

    private final ClaimService claimService = new ClaimService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        User loginUser = (User) request.getSession().getAttribute("loginUser");
        String applicant = loginUser == null ? "" : loginUser.getUsername();
        request.setAttribute("claimList", claimService.myClaims(applicant));
        request.getRequestDispatcher("/WEB-INF/jsp/my-claims.jsp").forward(request, response);
    }
}
