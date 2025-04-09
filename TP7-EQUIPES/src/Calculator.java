package src;

import java.util.ArrayList;
import java.util.Arrays;

public class Calculator {

    /**
     * Calcule le coût minimum des messages à envoyer entre les équipes.
     * 
     * @param distToReferee Un tableau contenant les distances des équipes à l'arbitre.
     * @param distFromReferee Un tableau contenant les distances des équipes depuis l'arbitre.
     * @param nbTeam Le nombre d'équipes disponibles.
     * @param p L'instance de la classe Parser contenant des informations sur le problème.
     * @return Le coût minimum total des communications entre les équipes.
     */
    public static long minCostMessages(long[] distToReferee, long[]distFromReferee , int nbTeam, Parser p) {
        long[] tab = new long[distToReferee.length];
        for (int i = 0; i < tab.length; i++) {
            tab[i] = distToReferee[i] + distFromReferee[i];
        }
        //System.out.println("Tableau des totaux :"+Arrays.toString(tab));
        Arrays.sort(tab);
        //System.out.println("Tableau des totaux trié :"+Arrays.toString(tab));
        long[][] values = new long[nbTeam][tab.length];
        for(int j = 0; j < tab.length; j++) {
            values[0][j] = finalCost(Arrays.copyOfRange(tab, 0, j+1)); // on initialise la première ligne
        }
        // System.out.println(Arrays.toString(values[0])); // affichage de la première ligne (coût avec un seul groupe)
        for (int i = 1; i < nbTeam; i++) {
            for(int j = 0; j < tab.length; j++) {
                if(j > 0) {
                    values[i][j] = valueOfBox(i, j, values, tab);
                }
                else values[i][j] = 0;
            }
        }

        return values[values.length-1][values[values.length-1].length-1];
    }

    /**
     * Calcule le coût total des communications d'une équipe.
     * Le coût est calculé en fonction du nombre d'éléments dans l'équipe, chaque joueur communique avec tous les autres.
     * 
     * @param team Le tableau des joueurs d'une équipe.
     * @return Le coût total des communications pour l'équipe.
     */
    public static long finalCost(long[] team) {
        long totalCost = 0;
        for (long player : team) {
            totalCost += player * (team.length - 1);
        }
        return totalCost;
    }

    /**
     * Effectue l'algorithme de Dijkstra pour calculer les distances les plus courtes depuis un sommet donné dans un graphe.
     * 
     * @param adjacence La matrice d'adjacence représentant le graphe. Les poids des arêtes sont les distances entre les sommets.
     * @param depart Le sommet de départ à partir duquel les distances sont calculées.
     * @param p L'instance de la classe Parser contenant des informations sur le problème, comme le nombre de sommets.
     * @return Un tableau des distances les plus courtes entre le sommet de départ et les autres sommets. Ici, il est tronqué pour n'avoir que les sommets qui contiennent des joueurs.
     */
    public static long[] dijkstra(long[][] adjacence, int depart, Parser p){
        
        long[] distances = new long[p.nbSommets]; // On stocke les distances dans un tableau d'entiers
        ArrayList<Integer> non_marques = new ArrayList<>(); // Les sommets non marques sont dans une Arraylist que l'on videra au fur et à mesure
        Arrays.fill(distances, Integer.MAX_VALUE); // On initialise toutes les distances à Integer.MAX_VALUE
        distances[depart] = 0; // Sauf celle du sommet de départ, qui sera églae à 0

        for (int i = 0; i < p.nbSommets; i++) { // On ajoute tous les sommets à l'ArrayList des non marqués
            non_marques.add(i);
        }

        while (!non_marques.isEmpty()) { // Tant qu'il reste des sommets qui n'ont pas été visités

            //System.out.println("Non marqués : "+non_marques.toString());

            // On trouve le sommet non marqué de distance minimale

            long minDist = Integer.MAX_VALUE;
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
                if (adjacence[sommetPoidsMin][voisin] != Integer.MAX_VALUE && distances[sommetPoidsMin] != Integer.MAX_VALUE &&
                    distances[sommetPoidsMin] + adjacence[sommetPoidsMin][voisin] < distances[voisin]) {

                    distances[voisin] = distances[sommetPoidsMin] + adjacence[sommetPoidsMin][voisin];
                }
            }
        }

        return Arrays.copyOfRange(distances, 0, p.nbJoueurs); // On renvoie uniquement les distances aux n premiers sommets (ceux où sont les joueurs)
    }

    /**
     * Cette fonction permet d'utiliser la matrice d'adjacence dans l'algorithme de Dijkstra :
     *      - Dans son état "normal" (l'arc va de i vers j) l'algorithme de Dijkstra permet de trouver le plus court chemin d'un sommet vers tous les autres
     *      - Dans son état "symétrique" (de j vers i) il permet de trouver le plus court chemin de tous les sommets pour aller vers un sommet visé (ici, l'arbitre)
     * @param adjacence la matrice initiale
     * @return la matrice "symétrique"
     */
    public static long[][] symetrique(long[][] adjacence){
        long[][] result = new long[adjacence.length][adjacence.length];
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
    public static String[] to_string_arr(int[][] arr){
        String[] result = new String[arr.length];
        for(int i=0;i<arr.length;i++){
            result[i] = java.util.Arrays.toString(arr[i])+"\n";
        }
        return result;
    }

    /**
     * 
     * @param i,j coordonnée de la case actuelle
     * @param values matrice associant le cout d'envoi d'une équipe par rapport au nombre de joueur
     * @param tab le cout d'aller retour d'un joueur à l'arbitre pour chaque joueur
     * @return la valeur d'une case (donc le cout d'une équipe pour un certain nombre de joueur)
     */
    private static long valueOfBox(int i, int j, long[][] values, long[] tab) {
        long minimum = Long.MAX_VALUE;
        for(int k = j-1; k >= i; k--) {
            long x = values[i-1][k] + finalCost(Arrays.copyOfRange(tab, k+1, j+1));
            if(minimum > x) {
                minimum = x;
            } else {
                return minimum;
            }
        }
        return minimum;
    }
}
