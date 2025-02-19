public class Sommet{

    private int numero;
    private boolean marque;

    public Sommet(int numero){
        this.numero = numero;
        this.marque = false;
    }

    public int getNumero(){
        return this.numero;
    }
    public boolean getMarque(){
        return this.marque;
    }
    
    public void marquer(){
        this.marque = true;
    }
    public void demarquer(){
        this.marque = false;
    }

    public boolean equals(Sommet s){
        return s.getNumero() == this.numero ;
    }

    public String toString(){
        return ("Numéro : "+this.numero+" | Marqué : "+this.marque);
    }
}