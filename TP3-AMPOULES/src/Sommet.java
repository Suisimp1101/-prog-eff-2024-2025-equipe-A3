package src;

import java.util.*;

public class Sommet{

    private int numero;
    private Set<Integer> lampes;
    private boolean marque;

    public Sommet(int numero){
        this.numero = numero;
        this.marque = false;
        this.lampes = new HashSet<>();
    }

    public int getNumero(){
        return this.numero;
    }
    public boolean getMarque(){
        return this.marque;
    }
    public Set<Integer> getLampes(){
        return this.lampes;
    }
    
    public void marquer(){
        this.marque = true;
    }
    public void demarquer(){
        this.marque = false;
    }

    public void ajouteLampe(int lampe){
        this.lampes.add(lampe);
    }

    public boolean equals(Sommet s){
        return s.getNumero() == this.numero ;
    }

    public String toString(){
        return ("Numéro : "+this.numero+" | Marqué : "+this.marque);
    }
}