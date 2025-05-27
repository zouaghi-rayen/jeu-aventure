package fr.insarouen.iti.compilation.exceptions;


public class VariableDejaDefinieException extends LecteurGrammaireException {
    public VariableDejaDefinieException(String message) {
        super(message);
    }
    public VariableDejaDefinieException(String message, Throwable cause) {
        super(message, cause);
    }
}
