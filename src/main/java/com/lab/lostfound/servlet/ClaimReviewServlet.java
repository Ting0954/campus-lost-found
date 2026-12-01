package com.lab.lostfound.servlet;

import com.lab.lostfound.entity.User;
import com.lab.lostfound.exception.BusinessException;
import com.lab.lostfound.service.ClaimService;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * 发布者审核：POST /claims/review，decision=approve/reject。
 */
public class ClaimReviewServlet extends HttpServlet {

    private final ClaimService claimService = new ClaimService();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        User loginUser = (User) request.getSession().getAttribute("loginUser");
        String reviewer = loginUser == null ? null : loginUser.getUsername();
        Integer claimId;
        try {
            claimId = Integer.valueOf(request.getParameter("claimId").trim());
        } catch (RuntimeException e) {
            response.sendRedirect(request.getContextPath() + "/myitems?msg=err");
            return;
        }
        String decision = request.getParameter("decision");
        try {
            claimService.review(claimId, reviewer, decision);
            response.sendRedirect(request.getContextPath() + "/myitems?msg=review");
        } catch (BusinessException e) {
            response.sendRedirect(request.getContextPath() + "/myitems?msg=err");
        }
    }
}
