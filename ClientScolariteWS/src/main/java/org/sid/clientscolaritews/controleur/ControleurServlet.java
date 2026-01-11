package org.sid.clientscolaritews.controleur;

import org.sid.clientscolaritews.forms.beans.NoteForm;
import proxy.Note;
import proxy.ScolariteWS;
import proxy.ScolariteWS_Service;

import java.io.*;
import java.util.List;
import java.util.Vector;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@WebServlet(name = "ControleurServlet", urlPatterns = {"/controleur"})
public class ControleurServlet extends HttpServlet {


    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        NoteForm noteForm = new NoteForm();
        ScolariteWS_Service service = new ScolariteWS_Service();
        ScolariteWS port = service.getScolariteWSPort();
        
        noteForm.setNumInscription(request.getParameter("numInscription"));
        List<Note> notesList = port.getNotes(noteForm.getNumInscription());
        noteForm.setLesNotes(new Vector<>(notesList));
        
        HttpSession session = request.getSession();
        session.setAttribute("noteForm", noteForm);
        response.sendRedirect("Notes.jsp");
    }
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }
}
