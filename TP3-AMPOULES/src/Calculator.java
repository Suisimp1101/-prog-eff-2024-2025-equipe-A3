package src;

public class Calculator {

    private Graphe graphe;
    private int[] switches;

    public Calculator(Graphe graphe){
        this.graphe = graphe;
        this.switches = new int[graphe.nombreSommets()];
    }

    /*public boolean noSwitch(Arete a){
        return a.getCouleur() == 0;
    }*/
   public boolean pretraitement(int[] switches) {
        for (Arete arete : graphe.aretes.values()) {
            if (arete.isNull() && arete.getCouleur() != 0) {
                return false;
            }
            if (arete.singleButton()) {
                if(arete.getCouleur()==0){
                    this.graphe.supprimerSommet(arete.autreSommet(null));
                    this.graphe.supprimerArete(arete);
                    continue;
                }else{
                    switches[arete.getLampe()] += (3 - arete.getCouleur());
                }
            }
        }
        return true;
    }

    public int singleSwitch(Arete a,Sommet s){ //s = sommet qui ne sera pas Null ? 
        if(a.contient(s)){
            return (a.getCouleur() + switches[s.getNumero()]) % 3; //fait la somme du nombre de switchs fait sur l'interrupteur et de la couleur de la lampe et renvoie le tout modulo 3
        }else{
            return -1;  //renvoie -1 en cas d'erreur
        }
    }

    public int twoSwitches(Arete a, Sommet s, Sommet t){
        if(a.contient(s) && a.contient(t)){
            return (a.getCouleur() + switches[s.getNumero()] + switches[t.getNumero()]) % 3; //fait la somme du nombre de switchs fait sur l'interrupteur et de la couleur de la lampe et renvoie le tout modulo 3
        }else{
            return -1;  //renvoie -1 en cas d'erreur
        }
    }

    public int solution(){
        /*faire les noSwitch, puis single et ensuite double puis renvoie la somme des elements du tableau switches (ou -1 si pas de solutions)*/ 
        return 1;
    }
    
}
// on prend un sommet, les aretes sont les ampoules, on traite chaque composante connexe séparément, (parcours en largeur ou profondeur)
// pour 2 interrupteurs a et b
// (na + ninitial + nb)%3 == 0