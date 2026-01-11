<%--
  Created by IntelliJ IDEA.
  User: gianlucaaaa
  Date: 12/30/2025
  Time: 12:45 PM
  To change this template use File | Settings | File Templates.
--%>
<%@page contentType="text/html" pageEncoding="UTF-8" %>
<%@page import="org.sid.clientscolaritews.forms.beans.User" %>
<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>R&eacute;sultat</title>
    <style type="text/css">
        h1{ margin-top: 20px;
            width : 400px;
            margin-left: auto;
            margin-right: auto;
            background-color: lemonchiffon;
            font-size: 26px;
        }
    </style>
</head>
<body>
<%
    User u = (User)session.getAttribute("user");
%>
<h1>
    Votre login est : <%= u.getLogin() %><br />
    Votre mot de passe est : <%= u.getPassword() %>
</h1>
</body>
</html>
