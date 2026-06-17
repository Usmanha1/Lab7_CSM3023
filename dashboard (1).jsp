<%-- 
    Document   : dashboard
    Created on : 20 May 2026, 3:18:30 pm
    Author     : asmawi
--%>

<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<%
    // Set session untuk mock login
    String matricNo = request.getParameter("matric_no");
    if(matricNo != null && !matricNo.isEmpty()){
        session.setAttribute("matric_no", matricNo);
    }
    
    // Check if logged in
    if(session.getAttribute("matric_no") == null){
        response.sendRedirect("login.html");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head><title>Dashboard</title></head>
<body>
    <h2>Welcome, <%= session.getAttribute("matric_no") %>!</h2>
    <a href="SubjectServlet?action=view">Manage Subjects</a> |
    <a href="login.html">Logout</a>
</body>
</html>