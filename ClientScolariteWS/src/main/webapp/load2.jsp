<%--
  Created by IntelliJ IDEA.
  User: gianlucaaaa
  Date: 12/30/2025
  Time: 12:45 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="org.sid.clientscolaritews.forms.beans.User" %>
<jsp:useBean id="u" class="org.sid.clientscolaritews.forms.beans.User" scope="session"/>
<jsp:setProperty name="u" property="login" param="login"/>
<jsp:setProperty name="u" property="password" param="password"/>
<jsp:forward page="affiche2.jsp" />
<html>
<head>
    <title>Title</title>
</head>
<body>
<form action="load2.jsp" method="post"> </form>

</body>
</html>
