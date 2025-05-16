/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package fr.insarouen.iti.compilation.lightgrep.automate;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;


public class LettreMaj {
    private static Character[] caracteresPossibles = {'A','b','c','d','e','f','g','h','i','j','k','l','m','n','o','p','q','r','s','t','u','v','w','x','y','z'};
    
    private static Set<Lettre> lettresPossibles = new HashSet<>();
    static {
        for(Character caractere: caracteresPossibles)
            lettresPossibles.add(new Lettre(caractere));
    }
    
    public static Lettre epsilon = new Lettre();
    
    private Character leCaractere;

    public static Set<Lettre> toutesLesLettresPossibles() {
        return lettresPossibles;
    }
    
    private Lettre() {
        leCaractere = null;
    }

    public Lettre(Character lettre) {
        this.leCaractere = lettre;
    }
    
    public boolean estEpsilon() {
        return leCaractere == null;
    }
    
    @Override
    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (!(obj instanceof Lettre)) {
            return false;
        }
        Lettre autre = (Lettre)obj;
        if (leCaractere == null) {
            if (autre.leCaractere == null)
                return true;
            else
                return false;
        } else {
            if (autre.leCaractere == null)
                return false;
            else
                return leCaractere.equals(autre.leCaractere);            
        }
    }
    
    @Override
    public int hashCode() {
        int hash = 7;
        hash = 67 * hash;
        if (leCaractere != null)
            hash = hash + leCaractere.hashCode();
        return hash;
    }  
    
    @Override
    public String toString() {
        if(leCaractere == null)
            return "€";
        else
            return leCaractere.toString();
    }
}
