import java.util.*;

class Graphe {

    public Map<Integer, Sommet> sommets;
    public Set<Arete> aretes;
    
    public Graphe(int maxSommets) {
        sommets = new HashMap<>(maxSommets);
        aretes = new HashSet<>();
    }
    
    public int nombreSommets() {
        return sommets.size();
    }
    
    public Iterator<Sommet> sommets() {
        return sommets.values().iterator();
    }
    
    public int nombreAretes() {
        return aretes.size();
    }
    
    public Iterator<Arete> aretes() {
        return aretes.iterator();
    }
    
    public Sommet sommet(int numero) {
        return sommets.get(numero);
    }
    
    public Arete arete(Sommet a, Sommet b) {
        for (Arete ar : aretes) {
            if (ar.autreSommet(b).equals(a)){
                return ar;
            }
        }
        return null;
    }
    
    public Sommet insererSommet(int numero) {
        if (!sommets.containsKey(numero)) {
            Sommet s = new Sommet(numero);
            sommets.put(numero, s);
            return s;
        }
        return sommets.get(numero);
    }
    
    public Arete insererArete(int lampe, Sommet a, Sommet b) {
        if (a != null && b != null && !a.equals(b) && arete(a, b) == null) {
            Arete ar = new Arete(lampe, a, b);
            aretes.add(ar);
            return ar;
        }
        return null;
    }
    
    public void supprimerSommet(Sommet sommet) {
        if (sommet != null) {
            aretes.removeIf(ar -> ar.retire(sommet)==-1);
            sommets.remove(sommet.getNumero());
        }
    }
    
    public void supprimerArete(Arete arete) {
        aretes.remove(arete);
    }
    
    public Iterator<Sommet> sommetsVoisins(Sommet s) {
        List<Sommet> voisins = new ArrayList<>();
        for (Arete ar : aretes) {
            if (ar.contient(s)) {
                voisins.add(ar.autreSommet(s));
            }
        }
        return voisins.iterator();
    }
}