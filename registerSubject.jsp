<%-- 
    Document   : registerSubject
    Created on : 20 May 2026, 3:32:22 pm
    Author     : asmawi
--%>

<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<%
    if(session.getAttribute("matric_no") == null){
        response.sendRedirect("../login.html");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head><title>Register New Subject</title></head>
<body>
    <h2>Register Subject</h2>
    <form action="<%=request.getContextPath()%>/SubjectServlet" method="POST">
        <input type="hidden" name="action" value="add">
        
        Subject Code: <input type="text" name="subject_code" required><br><br>
        Subject Name: <input type="text" name="subject_name" required><br><br>
        
        <input type="submit" value="Daftar">
    </form>
    <br>
    <a href="<%=request.getContextPath()%>/SubjectServlet?action=view">Back to List</a>
</body>
</html>