/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */

package com.lab.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.*;

public class LoginUserServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String matricNo = request.getParameter("matricNo");
        String password = request.getParameter("password");
        
        if (matricNo != null && !matricNo.trim().isEmpty()) {
            HttpSession session = request.getSession();
            session.setAttribute("matricNo", matricNo);
            
            response.sendRedirect("dashboard.jsp");
        } else {
            response.sendRedirect("login.html");
        }
    }
}