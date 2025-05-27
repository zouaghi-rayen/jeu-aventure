package fr.insarouen.iti.compilation.exceptions;

import fr.insarouen.iti.compilation.LecteurGrammaire;

public class LecteurGrammaireException extends Exception {
    public LecteurGrammaireException(String message) {
        super(message);
    }
    public LecteurGrammaireException(String message, Throwable cause) {}
}
