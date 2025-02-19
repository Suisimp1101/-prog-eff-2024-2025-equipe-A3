public class Arete{

    private final int lampe;
    private Sommet[] extremites = new Sommet[2];

    public Arete(int lampe, Sommet s1, Sommet s2){
        this.lampe = lampe;
        this.extremites[0] = s1;
        this.extremites[1] = s2;
    }
    public Arete(int lampe, Sommet s1){
        this(lampe, s1, null);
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
        else if (s.equals(extremites[1])){
            extremites[1] = null;
        }
        if(extremites[0] == null && extremites[1] == null){
            return -1;
        }
        return 0;
    }

    public int getLampe(){
        return this.lampe;
    }

    public boolean equals(Arete a){
        return a.lampe == this.lampe && a.extremites.equals(this.extremites);
    }

    public String toString(){
        return ("Lampe : "+this.lampe+" | Sommets : "+this.extremites[0]+", "+this.extremites[1]);
    }
}