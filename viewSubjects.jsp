<%-- 
    Document   : viewSubjects
    Created on : 20 May 2026, 3:32:56 pm
    Author     : asmawi
--%>

<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.lab.bean.SubjectBean" %>
<%
    if(session.getAttribute("matric_no") == null){
        response.sendRedirect("../login.html");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head><title>My Subjects</title></head>
<body>
    <h2>Registered Subjects for <%= session.getAttribute("matric_no") %></h2>
    <a href="subject/registerSubject.jsp">Add New Subject</a><br><br>
    
    <table border="1" cellpadding="5">
        <tr>
            <th>ID</th>
            <th>Subject Code</th>
            <th>Subject Name</th>
            <th>Actions</th>
        </tr>
        <% 
            List<SubjectBean> subjectList = (List<SubjectBean>) request.getAttribute("listSubject");
            if(subjectList != null && !subjectList.isEmpty()){
                for (SubjectBean s : subjectList) { 
        %>
            <tr>
                <td><%= s.getId() %></td>
                <td><%= s.getSubjectCode() %></td>
                <td><%= s.getSubjectName() %></td>
                <td>
                    <a href="<%=request.getContextPath()%>/SubjectServlet?action=edit&id=<%= s.getId() %>">Kemaskini</a> | 
                    <a href="<%=request.getContextPath()%>/SubjectServlet?action=delete&id=<%= s.getId() %>" onclick="return confirm('Are you sure you want to delete this subject?');">Padam</a>
                </td>
            </tr>
        <% 
                } 
            } else {
        %>
            <tr>
                <td colspan="4">No subjects registered yet.</td>
            </tr>
        <%  } %>
    </table>
    <br>
    <a href="dashboard.jsp">Back to Dashboard</a>
</body>
</html>