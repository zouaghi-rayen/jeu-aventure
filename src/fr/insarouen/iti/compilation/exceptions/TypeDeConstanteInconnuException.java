package fr.insarouen.iti.compilation.exceptions;

public class TypeDeConstanteInconnuException extends LecteurGrammaireException {
    public TypeDeConstanteInconnuException(String message) {
        super(message);
    }
    public TypeDeConstanteInconnuException(String message, Throwable cause) {
        super(message, cause);
    }
}
