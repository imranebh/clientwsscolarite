
package proxy;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for AddNote complex type</p>.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.</p>
 * 
 * <pre>{@code
 * <complexType name="AddNote">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="numInscription" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="matiere" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="note" type="{http://www.w3.org/2001/XMLSchema}double"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "AddNote", propOrder = {
    "numInscription",
    "matiere",
    "note"
})
public class AddNote {

    protected String numInscription;
    protected String matiere;
    protected double note;

    /**
     * Gets the value of the numInscription property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNumInscription() {
        return numInscription;
    }

    /**
     * Sets the value of the numInscription property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNumInscription(String value) {
        this.numInscription = value;
    }

    /**
     * Gets the value of the matiere property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMatiere() {
        return matiere;
    }

    /**
     * Sets the value of the matiere property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMatiere(String value) {
        this.matiere = value;
    }

    /**
     * Gets the value of the note property.
     * 
     */
    public double getNote() {
        return note;
    }

    /**
     * Sets the value of the note property.
     * 
     */
    public void setNote(double value) {
        this.note = value;
    }

}
