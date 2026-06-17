/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.lab.controller;

import com.lab.bean.SubjectBean;
import com.lab.dao.SubjectDAO;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class SubjectServlet extends HttpServlet {
    private SubjectDAO subjectDAO;

    public void init() {
        subjectDAO = new SubjectDAO();
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("matric_no") == null) {
            response.sendRedirect(request.getContextPath() + "/login.html");
            return;
        }

        String action = request.getParameter("action");
        if (action == null) action = "view";

        try {
            switch (action) {
                case "add":
                    insertSubject(request, response);
                    break;
                case "delete":
                    deleteSubject(request, response);
                    break;
                case "edit":
                    showEditForm(request, response);
                    break;
                case "update":
                    updateSubject(request, response);
                    break;
                default:
                    listSubjects(request, response);
                    break;
            }
        } catch (SQLException ex) {
            throw new ServletException(ex);
        }
    }

    private void listSubjects(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException, ServletException {
        HttpSession session = request.getSession();
        String matricNo = (String) session.getAttribute("matric_no");
        List<SubjectBean> listSubject = subjectDAO.selectAllSubjects(matricNo);
        request.setAttribute("listSubject", listSubject);
        request.getRequestDispatcher("subject/viewSubjects.jsp").forward(request, response);
    }

    private void insertSubject(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException {
        HttpSession session = request.getSession();
        String matricNo = (String) session.getAttribute("matric_no");
        String subjectCode = request.getParameter("subject_code");
        String subjectName = request.getParameter("subject_name");

        SubjectBean newSubject = new SubjectBean();
        newSubject.setMatricNo(matricNo);
        newSubject.setSubjectCode(subjectCode);
        newSubject.setSubjectName(subjectName);

        subjectDAO.insertSubject(newSubject);
        response.sendRedirect("SubjectServlet?action=view");
    }

    private void showEditForm(HttpServletRequest request, HttpServletResponse response) throws SQLException, ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        SubjectBean existingSubject = subjectDAO.selectSubject(id);
        request.setAttribute("subject", existingSubject);
        request.getRequestDispatcher("subject/updateSubject.jsp").forward(request, response);
    }

    private void updateSubject(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException {
        HttpSession session = request.getSession();
        String matricNo = (String) session.getAttribute("matric_no");
        int id = Integer.parseInt(request.getParameter("id"));
        String subjectCode = request.getParameter("subject_code");
        String subjectName = request.getParameter("subject_name");

        SubjectBean subject = new SubjectBean();
        subject.setId(id);
        subject.setMatricNo(matricNo);
        subject.setSubjectCode(subjectCode);
        subject.setSubjectName(subjectName);

        subjectDAO.updateSubject(subject);
        response.sendRedirect("SubjectServlet?action=view");
    }

    private void deleteSubject(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException {
        HttpSession session = request.getSession();
        String matricNo = (String) session.getAttribute("matric_no");
        int id = Integer.parseInt(request.getParameter("id"));
        
        subjectDAO.deleteSubject(id, matricNo);
        response.sendRedirect("SubjectServlet?action=view");
    }
}