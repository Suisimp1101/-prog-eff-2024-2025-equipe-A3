package src;

import static java.lang.Math.min;

public class Calculator {
    /*public static int[] findCheapestPath(int n , int k ,Rail[] rails){
        int[] cheapest = new int[n];
        Arrays.fill(cheapest, -1); // on ecrit dans un tableau "vide" qu'on rempli petit a petit
        int index = 0;
        if(rails[index].getDistance() == 1){ //initialise si le rail de taille 1 est disponible
            cheapest[index] = rails[index].getPrix();
            index++;
        }
        for (int i = 1; i < n; i++){
            int minCurrPrice = Integer.MAX_VALUE;
            int leftIndex = 0;
            int rightIndex = i-1;
            while(leftIndex <= rightIndex){ // on teste toutes les combinaisons possible d'addition de 2 élements les moins chers
                if(cheapest[leftIndex] != -1 && cheapest[rightIndex] != -1){
                    if (cheapest[leftIndex] + cheapest[rightIndex] < minCurrPrice){
                        minCurrPrice = cheapest[leftIndex] + cheapest[rightIndex];
                    }
                }
                leftIndex++;
                rightIndex--;
            }
            // on compare l'element actuelle qu'on a calculé avec le prix de rail de taille i disponible
            if(index < k && rails[index].getDistance() == i+1){
                cheapest[i] = min(minCurrPrice,rails[index].getPrix());
                index++;
            } else {
                if (minCurrPrice == Integer.MAX_VALUE){
                    cheapest[i] = -1;
                } else {
                    cheapest[i] = minCurrPrice;
                }
            }
        }
        return cheapest;
    }*/

    public static int[] findCheapestPathButBetter(int n , int k , Rail[] rails){
        int[] cheapest = new int[n+1]; //Tableau qui associe un prix à une distance
        cheapest[0] = 0; //Une distance 0 coûte 0
        for(int i = 1; i<(n+1) ; i++){ //Pour chaque distance
            cheapest[i]=Integer.MAX_VALUE; //Infaisable avec les rails disponibles
            for(int j = 0 ; j<k ; j++){ //Pour chaque rail
                if(rails[j].getDistance()<=i){ //On regarde si la distance recherchée est au moins aussi grande que le rail étudié
                    if(cheapest[i-rails[j].getDistance()]!=Integer.MAX_VALUE){ //Si la distance recherché moins la taille du rail est une distance atteignable avec les rails disponibles
                        cheapest[i] = min( cheapest[i] ,  (cheapest[i-rails[j].getDistance()] + rails[j].getPrix()) ); //On vérifie le prix optimal
                    }
                }
            }
        }
        return cheapest;
    }
}
