<%-- 
    Document   : updateSubject
    Created on : 20 May 2026, 3:33:33 pm
    Author     : asmawi
--%>

<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="com.lab.bean.SubjectBean" %>
<%
    if(session.getAttribute("matric_no") == null){
        response.sendRedirect("../login.html");
        return;
    }
    SubjectBean subject = (SubjectBean) request.getAttribute("subject");
%>
<!DOCTYPE html>
<html>
<head><title>Update Subject</title></head>
<body>
    <h2>Update Subject Details</h2>
    <form action="<%=request.getContextPath()%>/SubjectServlet" method="POST">
        <input type="hidden" name="action" value="update">
        <input type="hidden" name="id" value="<%= subject != null ? subject.getId() : "" %>">
        
        Subject Code: <input type="text" name="subject_code" value="<%= subject != null ? subject.getSubjectCode() : "" %>" required><br><br>
        Subject Name: <input type="text" name="subject_name" value="<%= subject != null ? subject.getSubjectName() : "" %>" required><br><br>
        
        <input type="submit" value="Kemaskini">
    </form>
    <br>
    <a href="<%=request.getContextPath()%>/SubjectServlet?action=view">Cancel</a>
</body>
</html>