// CORRECTION : SoldeInsuffisantException doit heriter de Exception
// (exception controlee), pas de Object. Le constructeur appelle
// super(message) de la classe mere Exception.
public class SoldeInsuffisantException extends Exception {
    public SoldeInsuffisantException(String message) {
        super(message);
    }
}
