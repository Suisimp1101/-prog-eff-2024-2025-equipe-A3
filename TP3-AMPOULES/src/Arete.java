package src;

public class Arete{

    private final int lampe;
    private int couleur;
    private Sommet[] extremites = new Sommet[2];

    public Arete(int lampe, int couleur, Sommet s1){
        this.lampe = lampe;
        this.couleur = couleur;
        this.extremites[0] = s1;
        this.extremites[1] = null;
    }

    public int getLampe(){
        return this.lampe;
    }
    public int getCouleur(){
        return this.couleur;
    }

    public void ajouteSommet(Sommet s){
        if(this.extremites[0]==null){
            this.extremites[0] = s;
        }
        else{
            this.extremites[1] = s;
        }
    }

    public Sommet autreSommet(Sommet s){
        if (s.equals(extremites[0])){
            return extremites[1];
        }
        else if (s.equals(extremites[1])){
            return extremites[0];
        }
        else{
            return null;
        }
    }

    public boolean contient(Sommet s){
        return s.equals(extremites[0]) || s.equals(extremites[1]);
    }

    public int retire(Sommet s){
        if (s.equals(extremites[0])){
            extremites[0] = null;
        }
        if (s.equals(extremites[1])){
            extremites[1] = null;
        }
        if(extremites[0] == null && extremites[1] == null){
            return -1;
        }
        return 0;
    }

    public boolean equals(Arete a){
        return a.lampe == this.lampe && a.extremites.equals(this.extremites);
    }

    public String toString(){
        return ("Lampe : "+this.lampe+" | Couleur : "+this.couleur+" | Sommets : "+(this.extremites[0] != null ? this.extremites[0].getNumero() : "NULL")+", "+(this.extremites[1] != null ? this.extremites[1].getNumero() : "NULL"));
    }

    public boolean isNull(){
        return this.extremites[0]==null && this.extremites[1]==null;
    }

    public boolean singleButton(){
        return (this.extremites[0]==null && this.extremites[1]!=null)||(this.extremites[1]==null && this.extremites[0]!=null);
    }
}