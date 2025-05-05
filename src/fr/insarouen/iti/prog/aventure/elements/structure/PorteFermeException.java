package fr.insarouen.iti.prog.aventure.elements.structure;

import fr.insarouen.iti.prog.aventure.elements.structure.ElementStructurelException;

public class PorteFermeException extends ElementStructurelException{

    public PorteFermeException(String message){
        super(message);
    }
    
    public PorteFermeException(String message, Throwable cause){
        super(message,cause);
    }
}