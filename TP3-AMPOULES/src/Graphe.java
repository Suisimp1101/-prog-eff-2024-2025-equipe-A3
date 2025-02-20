package src;

import java.util.*;

class Graphe {

    public Map<Integer, Sommet> sommets;
    public Map<Integer, Arete> aretes;
    
    public Graphe(int nbBoutons, int nbLampes, int[] couleurs) {
        sommets = new HashMap<>(nbLampes);
        aretes = new HashMap<>(nbLampes);
        initAretes(nbLampes, couleurs);
    }

    private void initAretes(int nbLampes, int[] couleurs){
        for(int i=1; i<=nbLampes;i++){
            this.aretes.put(i, new Arete(i, couleurs[i-1],null));
        }
    }
    
    public int nombreSommets() {
        return sommets.size();
    }
    public int nombreAretes() {
        return aretes.size();
    }
    
    public Sommet getSommet(int numero) {
        return sommets.get(numero);
    }
    public Arete getArete(int lampe){
        return aretes.containsKey(lampe) ? aretes.get(lampe) : null ;
    }
    
    public Sommet insererSommet(int numero) {
        if (!sommets.containsKey(numero)) {
            Sommet s = new Sommet(numero);
            sommets.put(numero, s);
            return s;
        }
        return sommets.get(numero);
    }

    public Arete insererArete(int lampe, Sommet s) {
        this.aretes.get(lampe).ajouteSommet(s);
        s.ajouteLampe(lampe);
        return this.aretes.get(lampe);
    }
    
    public void supprimerSommet(Sommet sommet) {
        if (sommet != null) {
            aretes.values().removeIf(ar -> ar.retire(sommet)==-1);
            sommets.remove(sommet.getNumero());
        }
    }
    public void supprimerArete(Arete arete) {
        aretes.remove(arete.getLampe());
    }
    
    public Iterator<Sommet> sommetsVoisins(Sommet s) {
        List<Sommet> voisins = new ArrayList<>();
        for (int l : s.getLampes()) {
            voisins.add(this.aretes.get(l).autreSommet(s));
        }
        return voisins.iterator();
    }

    public List<Set<Integer>> parcoursProfondeur() {
    Set<Integer> visités = new HashSet<>();
    List<Set<Integer>> composantes = new ArrayList<>();
    
    for (Sommet s : sommets.values()) {
        if (!visités.contains(s.getNumero())) {
            Set<Integer> composante = new HashSet<>();
            Deque<Sommet> pile = new ArrayDeque<>();
            pile.push(s);

            while (!pile.isEmpty()) {
                Sommet courant = pile.pop();
                if (visités.add(courant.getNumero())) {
                    composante.add(courant.getNumero());
                    Iterator<Sommet> voisins = sommetsVoisins(courant);
                    while (voisins.hasNext()) {
                        Sommet voisin = voisins.next();
                        if (!visités.contains(voisin.getNumero())) {
                            pile.push(voisin);
                        }
                    }
                }
            }
            composantes.add(composante);
        }
    }
    return composantes;
}
}