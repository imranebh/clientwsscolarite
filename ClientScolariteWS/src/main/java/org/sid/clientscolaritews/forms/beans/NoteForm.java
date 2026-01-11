package org.sid.clientscolaritews.forms.beans;

import java.util.Vector;

public class NoteForm {
    private String numInscription;
    private Vector lesNotes = new Vector();
    public String getNumInscription() {
        return numInscription;
    }
    public Vector getLesNotes() {
        return lesNotes;
    }
    public void setNumInscription(String numInscription) {
        this.numInscription = numInscription;
    }
    public void setLesNotes(Vector lesNotes) {
        this.lesNotes = lesNotes;
    }
}



