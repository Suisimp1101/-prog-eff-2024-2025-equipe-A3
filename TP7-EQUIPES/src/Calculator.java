package src;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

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
    public  static int minCostMessages(int[] distToReferee, int[]distFromReferee , int nbTeam, Parser p){
        int[] tab = new int[distToReferee.length];
        for (int i = 0; i < tab.length; i++) {
            tab[i] = distToReferee[i]+distFromReferee[i];
        }
        //System.out.println("Tableau des totaux :"+Arrays.toString(tab));
        Arrays.sort(tab);
        //System.out.println("Tableau des totaux trié :"+Arrays.toString(tab));
        int totalSum = Arrays.stream(tab).sum();
        PriorityQueue<List<Integer>> teams = new PriorityQueue<>(Comparator.comparingInt(Calculator::totalCost));
        for (int i = 0; i < nbTeam; i++) {
            teams.add(new ArrayList<>());
        }
        for (int i = tab.length-1; i > 0; i--) {
            int currentCost = tab[i];
            totalSum -= currentCost;
            // Si le coût est supérieur à la somme des autres et qu'il reste des équipes vides, on le met seul dans une équipe
            if (currentCost > totalSum - currentCost && nbTeam > 1) {
                List<Integer> soloTeam = teams.poll();
                soloTeam.add(currentCost);
                teams.add(soloTeam);
                nbTeam--;
                //System.out.println("Equipe solo : "+soloTeam.toString());
            } else {
                List<Integer> team = teams.poll();
                if(team.size()==0){
                    nbTeam --;
                }
                team.add(currentCost);
                teams.add(team);
                //System.out.println("Equipe : "+team.toString());
            }
        }
        int min = 0;
        for (List<Integer> team : teams) {
            min += finalCost(team);
        }
        return min;
    }

    /**
     * Calcule le coût total des communications d'une équipe.
     * Le coût est calculé en fonction du nombre d'éléments dans l'équipe, chaque joueur communique avec tous les autres.
     * 
     * @param team La liste des joueurs d'une équipe.
     * @return Le coût total des communications pour l'équipe.
     */
    public static int finalCost(List<Integer> team) {
        int totalCost = 0;
        if (team.size() > 1) {
            for (Integer player : team) {
                totalCost += player * (team.size() - 1);
            }
        }
        return totalCost;
    }

    /**
     * Calcule la "priorité" d'entrée d'une équipe en fonction du coût total de ses communications.
     * Cette méthode est utilisée par la structure PriorityQueue pour trier les équipes selon leur coût.
     * 
     * @param team La liste des joueurs d'une équipe.
     * @return Le coût total des communications pour l'équipe, qui sera utilisé pour la comparaison dans la PriorityQueue.
     */
    public static int totalCost(List<Integer> team) {
        int totalCost = 0;
        if (team.size() > 1) {
            for (Integer player : team) {
                totalCost += player * (team.size() - 1);
            }
        }else if (team.size() == 1) { // permet de distinguer entre elles les équipas à élément unique
            totalCost = team.get(0);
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
    public static int[] dijkstra(int[][] adjacence, int depart, Parser p){
        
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
                if (adjacence[sommetPoidsMin][voisin] != Integer.MAX_VALUE && distances[sommetPoidsMin] != Integer.MAX_VALUE &&
                    distances[sommetPoidsMin] + adjacence[sommetPoidsMin][voisin] < distances[voisin]) {

                    distances[voisin] = distances[sommetPoidsMin] + adjacence[sommetPoidsMin][voisin];
                }
            }
        }

        return Arrays.copyOfRange(distances, 0, p.nbJoueurs+1); // On renvoie uniquement les distances aux n premiers sommets (ceux où sont les joueurs)
    }

    /**
     * Cette fonction permet d'utiliser la matrice d'adjacence dans l'algorithme de Dijkstra :
     *      - Dans son état "normal" (l'arc va de i vers j) l'algorithme de Dijkstra permet de trouver le plus court chemin d'un sommet vers tous les autres
     *      - Dans son état "symétrique" (de j vers i) il permet de trouver le plus court chemin de tous les sommets pour aller vers un sommet visé (ici, l'arbitre)
     * @param adjacence la matrice initiale
     * @return la matrice "symétrique"
     */
    public static int[][] symetrique(int[][] adjacence){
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
    public static String[] to_string_arr(int[][] arr){
        String[] result = new String[arr.length];
        for(int i=0;i<arr.length;i++){
            result[i] = java.util.Arrays.toString(arr[i])+"\n";
        }
        return result;
    }

    
}
