package src;

import java.util.ArrayList;
import java.util.Arrays;

public class Calculator {

    public Parser p;

    public Calculator(Parser p){
        this.p = p;
    }

    public int[] dijkstra(int[][] adjacence, int depart){
        
        int[] distances = new int[p.nbSommets]; // On stocke les distances dans un tableau d'entiers
        ArrayList<Integer> non_marques = new ArrayList<>(); // Les sommets non marques sont dans une Arraylist que l'on videra au fur et à mesure
        Arrays.fill(distances, Integer.MAX_VALUE); // On initialise toutes les distances à Integer.MAX_VALUE
        distances[depart] = 0; // Sauf celle du sommet de départ, qui sera églae à 0

        for (int i = 0; i < p.nbSommets; i++) { // On ajoute tous les sommets à l'ArrayList des non marqués
            non_marques.add(i);
        }

        while (!non_marques.isEmpty()) { // Tant qu'il reste des sommets qui n'ont pas été visités

            //System.out.println("Non marqués : "+non_marques.toString());

            // On trouve le sommet non marqué de distance minimale

            int minDist = Integer.MAX_VALUE;
            //System.out.println(minDist);
            int sommetPoidsMin = -1;
            //System.out.println(Arrays.toString(distances));
            for (int sommet : non_marques) {
                if (distances[sommet] < minDist && distances[sommet] >= 0) {
                    minDist = distances[sommet];
                    //System.out.println("sommet : "+sommet+" nouvelle dist :"+distances[sommet]);
                    //System.out.println(Arrays.toString(distances));
                    sommetPoidsMin = sommet;
                }
                //System.out.println("sommet min = " + sommetPoidsMin + " distance min = " + minDist);
            }

            if (sommetPoidsMin == -1) break ; // Si la valeur n'a pas été changée, on interrompt la boucle

            non_marques.remove(Integer.valueOf(sommetPoidsMin)); // On marque ce sommet

            // Pour chaque sommet non marqué
            for (int voisin : non_marques) {
                if(distances[sommetPoidsMin] + adjacence[sommetPoidsMin][voisin] < distances[voisin] && adjacence[sommetPoidsMin][voisin] != -1){
                    distances[voisin] = distances[sommetPoidsMin] + adjacence[sommetPoidsMin][voisin];
                }
            }
        }

        return distances;
    }

    /**
     * Cette fonction permet d'utiliser la matrice d'adjacence dans l'algorithme de Dijkstra :
     *      - Dans son état "normal" (l'arc va de i vers j) l'algorithme de Dijkstra permet de trouver le plus court chemin d'un sommet vers tous les autres
     *      - Dans son état "symétrique" (de j vers i) il permet de trouver le plus court chemin de tous les sommets pour aller vers un sommet visé (ici, l'arbitre)
     * @param adjacence la matrice initiale
     * @return la matrice "symétrique"
     */
    public int[][] symetrique(int[][] adjacence){
        int[][] result = new int[adjacence.length][adjacence.length];
        for(int i=0;i<adjacence.length;i++){
            for(int j=0;j<adjacence.length;j++){
                result[i][j] = adjacence[j][i];
            }
        }
        return result;
    }

    /**
     * @param arr le tableau de tableaux que l'on veut afficher 
     * @return un tableau de chaines de caractères qui pourra être affiché avec Arrays.toString(tableau)     
     */
    public String[] to_string_arr(int[][] arr){
        String[] result = new String[arr.length];
        for(int i=0;i<arr.length;i++){
            result[i] = java.util.Arrays.toString(arr[i])+"\n";
        }
        return result;
    }

    
}
