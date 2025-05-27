package fr.insarouen.iti.compilation.exceptions;

public class VariableNonDefinieException extends LecteurGrammaireException {
    public VariableNonDefinieException(String message) {
        super(message);
    }
    public VariableNonDefinieException(String message, Throwable cause) {
      super(message, cause);
    }
}
