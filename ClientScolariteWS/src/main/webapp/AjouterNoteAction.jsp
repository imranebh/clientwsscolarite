<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="proxy.ScolariteWS_Service" %>
<%@ page import="proxy.ScolariteWS" %>
<%@ page import="java.io.PrintWriter" %>
<%
    PrintWriter res = response.getWriter();
    String numInscription = request.getParameter("numInscription");
    String matiere = request.getParameter("matiere");
    String noteStr = request.getParameter("note");

    if (numInscription != null && matiere != null && noteStr != null) {
        try {
            double note = Double.parseDouble(noteStr);

            ScolariteWS_Service service = new ScolariteWS_Service();
            ScolariteWS port = service.getScolariteWSPort();

            port.addNote(numInscription, matiere, note);

            // Redirect to the controller to refresh and display the notes for this student
            response.sendRedirect("controleur?numInscription=" + numInscription);
        } catch (NumberFormatException e) {
            res.println("Erreur: La note doit être un nombre valide.");
        } catch (Exception e) {
            res.println("Erreur lors de l'ajout de la note: " + e.getMessage());
        }
    } else {
        res.println("Erreur: Tous les champs sont obligatoires.");
    }
%>