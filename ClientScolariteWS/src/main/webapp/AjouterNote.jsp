<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Ajouter une Note</title>
</head>
<body>
<h1>Ajouter une nouvelle note</h1>
<form action="AjouterNoteAction.jsp" method="post">
    <table>
        <tr>
            <td><label for="numInscription">Num Inscription :</label></td>
            <td><input type="text" id="numInscription" name="numInscription" required/></td>
        </tr>
        <tr>
            <td><label for="matiere">Matière :</label></td>
            <td><input type="text" id="matiere" name="matiere" required/></td>
        </tr>
        <tr>
            <td><label for="note">Note :</label></td>
            <td><input type="number" step="0.01" id="note" name="note" required/></td>
        </tr>
        <tr>
            <td colspan="2"><input type="submit" value="Ajouter"/></td>
        </tr>
    </table>
</form>
</body>
</html>