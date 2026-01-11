<%--
  Created by IntelliJ IDEA.
  User: gianlucaaaa
  Date: 12/30/2025
  Time: 12:44 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%@page import="org.sid.clientscolaritews.forms.beans.User" %>
<%
    String l = request.getParameter("login");
    String p = request.getParameter("password");
    User u = new User();
    u.setLogin(l);
    u.setPassword(p);
    session.setAttribute("user", u);
    response.sendRedirect("affiche.jsp");
%>
<html>
<head>
    <title>Title</title>
</head>
<body>

</body>
</html>
