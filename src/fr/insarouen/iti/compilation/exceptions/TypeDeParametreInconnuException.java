package fr.insarouen.iti.compilation.exceptions;

public class TypeDeParametreInconnuException extends LecteurGrammaireException {
    public TypeDeParametreInconnuException(String message) {
        super(message);
    }
    public TypeDeParametreInconnuException(String message, Throwable cause) {
        super(message, cause);
    }
}
