<%--
  Created by IntelliJ IDEA.
  User: gianlucaaaa
  Date: 12/30/2025
  Time: 12:46 PM
  To change this template use File | Settings | File Templates.
--%>
<%@page contentType="text/html" pageEncoding="UTF-8" language="java"%>
<%@page import="org.sid.clientscolaritews.forms.beans.*" %>
<%@page import="java.util.*" %>
<%@page import="proxy.Note" %>
<%
    NoteForm noteForm;
    if (session.getAttribute("noteForm") == null) {
        noteForm = new NoteForm();
    } else {
        noteForm = (NoteForm) session.getAttribute("noteForm");
    }
    Iterator it = noteForm.getLesNotes().iterator();
    double somme = 0.0;
    int compteur = 0;
%>
<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Gestion des notes</title>
</head>
<body>
<form action="controleur" method="post">
    <table>
        <tr>
            <td>
                <label for="numInscription">Num Inscription : </label>
                <input type="text" id="numInscription" name="numInscription" />
                <input type="submit" id="action" name="action" value="OK" size="10" />
            </td>
        </tr>
    </table>
</form>
<table style="width: 80%;" border="1">
    <tr>
        <th>Matière</th>
        <th>Note</th>
    </tr>
    <%
        while (it.hasNext()) {
            Note note = (Note) it.next();
            somme += note.getNote();
            compteur++;
    %>
    <tr>
        <td><%= note.getMatiere()%></td>
        <td><%= note.getNote()%></td>
    </tr>
    <%
        }
    %>
    <tr>
        <td><label>Moyenne : </label></td>
        <td><%= somme / compteur %></td>
    </tr>
</table>
</body>
</html>
