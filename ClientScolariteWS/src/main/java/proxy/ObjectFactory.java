
package proxy;

import javax.xml.namespace.QName;
import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlElementDecl;
import jakarta.xml.bind.annotation.XmlRegistry;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the proxy package. 
 * <p>An ObjectFactory allows you to programmatically 
 * construct new instances of the Java representation 
 * for XML content. The Java representation of XML 
 * content can consist of schema derived interfaces 
 * and classes representing the binding of schema 
 * type definitions, element declarations and model 
 * groups.  Factory methods for each of these are 
 * provided in this class.
 * 
 */
@XmlRegistry
public class ObjectFactory {

    private static final QName _AddNote_QNAME = new QName("http://ws/", "AddNote");
    private static final QName _AddNoteResponse_QNAME = new QName("http://ws/", "AddNoteResponse");
    private static final QName _GetMoyenne_QNAME = new QName("http://ws/", "GetMoyenne");
    private static final QName _GetMoyenneResponse_QNAME = new QName("http://ws/", "GetMoyenneResponse");
    private static final QName _GetNotes_QNAME = new QName("http://ws/", "GetNotes");
    private static final QName _GetNotesForm_QNAME = new QName("http://ws/", "GetNotesForm");
    private static final QName _GetNotesFormResponse_QNAME = new QName("http://ws/", "GetNotesFormResponse");
    private static final QName _GetNotesResponse_QNAME = new QName("http://ws/", "GetNotesResponse");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: proxy
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link AddNote }
     * 
     * @return
     *     the new instance of {@link AddNote }
     */
    public AddNote createAddNote() {
        return new AddNote();
    }

    /**
     * Create an instance of {@link AddNoteResponse }
     * 
     * @return
     *     the new instance of {@link AddNoteResponse }
     */
    public AddNoteResponse createAddNoteResponse() {
        return new AddNoteResponse();
    }

    /**
     * Create an instance of {@link GetMoyenne }
     * 
     * @return
     *     the new instance of {@link GetMoyenne }
     */
    public GetMoyenne createGetMoyenne() {
        return new GetMoyenne();
    }

    /**
     * Create an instance of {@link GetMoyenneResponse }
     * 
     * @return
     *     the new instance of {@link GetMoyenneResponse }
     */
    public GetMoyenneResponse createGetMoyenneResponse() {
        return new GetMoyenneResponse();
    }

    /**
     * Create an instance of {@link GetNotes }
     * 
     * @return
     *     the new instance of {@link GetNotes }
     */
    public GetNotes createGetNotes() {
        return new GetNotes();
    }

    /**
     * Create an instance of {@link GetNotesForm }
     * 
     * @return
     *     the new instance of {@link GetNotesForm }
     */
    public GetNotesForm createGetNotesForm() {
        return new GetNotesForm();
    }

    /**
     * Create an instance of {@link GetNotesFormResponse }
     * 
     * @return
     *     the new instance of {@link GetNotesFormResponse }
     */
    public GetNotesFormResponse createGetNotesFormResponse() {
        return new GetNotesFormResponse();
    }

    /**
     * Create an instance of {@link GetNotesResponse }
     * 
     * @return
     *     the new instance of {@link GetNotesResponse }
     */
    public GetNotesResponse createGetNotesResponse() {
        return new GetNotesResponse();
    }

    /**
     * Create an instance of {@link Note }
     * 
     * @return
     *     the new instance of {@link Note }
     */
    public Note createNote() {
        return new Note();
    }

    /**
     * Create an instance of {@link NoteForm }
     * 
     * @return
     *     the new instance of {@link NoteForm }
     */
    public NoteForm createNoteForm() {
        return new NoteForm();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link AddNote }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link AddNote }{@code >}
     */
    @XmlElementDecl(namespace = "http://ws/", name = "AddNote")
    public JAXBElement<AddNote> createAddNote(AddNote value) {
        return new JAXBElement<>(_AddNote_QNAME, AddNote.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link AddNoteResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link AddNoteResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://ws/", name = "AddNoteResponse")
    public JAXBElement<AddNoteResponse> createAddNoteResponse(AddNoteResponse value) {
        return new JAXBElement<>(_AddNoteResponse_QNAME, AddNoteResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link GetMoyenne }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link GetMoyenne }{@code >}
     */
    @XmlElementDecl(namespace = "http://ws/", name = "GetMoyenne")
    public JAXBElement<GetMoyenne> createGetMoyenne(GetMoyenne value) {
        return new JAXBElement<>(_GetMoyenne_QNAME, GetMoyenne.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link GetMoyenneResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link GetMoyenneResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://ws/", name = "GetMoyenneResponse")
    public JAXBElement<GetMoyenneResponse> createGetMoyenneResponse(GetMoyenneResponse value) {
        return new JAXBElement<>(_GetMoyenneResponse_QNAME, GetMoyenneResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link GetNotes }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link GetNotes }{@code >}
     */
    @XmlElementDecl(namespace = "http://ws/", name = "GetNotes")
    public JAXBElement<GetNotes> createGetNotes(GetNotes value) {
        return new JAXBElement<>(_GetNotes_QNAME, GetNotes.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link GetNotesForm }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link GetNotesForm }{@code >}
     */
    @XmlElementDecl(namespace = "http://ws/", name = "GetNotesForm")
    public JAXBElement<GetNotesForm> createGetNotesForm(GetNotesForm value) {
        return new JAXBElement<>(_GetNotesForm_QNAME, GetNotesForm.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link GetNotesFormResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link GetNotesFormResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://ws/", name = "GetNotesFormResponse")
    public JAXBElement<GetNotesFormResponse> createGetNotesFormResponse(GetNotesFormResponse value) {
        return new JAXBElement<>(_GetNotesFormResponse_QNAME, GetNotesFormResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link GetNotesResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link GetNotesResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://ws/", name = "GetNotesResponse")
    public JAXBElement<GetNotesResponse> createGetNotesResponse(GetNotesResponse value) {
        return new JAXBElement<>(_GetNotesResponse_QNAME, GetNotesResponse.class, null, value);
    }

}
