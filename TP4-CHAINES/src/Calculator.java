package src;

import java.util.Iterator;
import java.util.Map;
import java.util.Set;


public class Calculator {
    // n = nombre de sous chaines
    // sous_chaines = map de la sous chaine et sa position
    // texte = texte dans lequel on cherche
    public static String[] findShortest (int n , Map<String,Integer> sous_chaines , String texte){
        int compteur = 0; //Nombres de chaînes trouvées
        int max = 0; //Fin de la sous chaîne qu'on considère comme minimale et complète
        int min = 0; //Début de la sous chaîne qu'on considère comme minimale et complète
        String minstring=""; //La sous chaine au début de la solution à renvoyer
        int tailleSolution = Integer.MAX_VALUE; //Pour connaitre la taille de la chaîne à renvoyer
        int indiceSolution = 0; //Indice du début de la solution
        Set<String> keySet = sous_chaines.keySet(); //Liste des clés
        Iterator<String> premierElement = keySet.iterator(); //Itérateur de la liste des clés
        if(premierElement.hasNext()){ //Si il y a au moins un élément
            minstring = premierElement.next(); //On le considère comme le minimum d'origine
        }
        for(int i = 0 ; i< texte.length() ; i++){ //On parcourt tout le texte
            for (Iterator<String> iterator = keySet.iterator(); iterator.hasNext();) { //Pour toutes les clés
                String next = iterator.next(); //Prochaine clé
                if (i+next.length()-1<=texte.length()-1){ //On évite les index out of bounds
                    if(next.equals(texte.substring(i,i+next.length()))){ //Si on a trouvé la sous chaine étudiée
                        if(sous_chaines.get(next)==-1){ //Si elle n'a jamais encore été vue 
                            compteur++;
                        }
                        sous_chaines.replace(next,i); //On donne sa nouvelle valeur
                        if(i+next.length() > max){ //Si on a un nouveau max
                            max = i+next.length(); //On le stocke
                        }
                        if(next.equals(minstring)){ //Si on vient de changer le minimum
                            minstring = getMin(sous_chaines); //On cherche le nouveau minimum
                            min = sous_chaines.get(minstring); //Et on stock le min
                        }
                        if(compteur == n){ //Si on a déjà trouvé toutes les sous chaines
                            if (tailleSolution>max-min){ //Si on a une chaîne plus optimale
                                tailleSolution = max-min; //On met à jour la taille finale
                                indiceSolution = min; //Et l'indice final
                            }
                        }
                    }
                }
            }
        }
        String[] solution = {"","",""}; //Solutions à renvoyer
        if(tailleSolution != Integer.MAX_VALUE){ //Si on a trouvé une solution
            solution[0] = String.valueOf(tailleSolution);
            solution[1] = String.valueOf(indiceSolution);
            solution[2] = texte.substring(indiceSolution,indiceSolution+tailleSolution);
        } else {
            solution[0] = "0";
            solution[1] = "0";
            solution[2] = "";
        }
        return(solution);
    }

    public static String getMin(Map<String,Integer> sous_chaines){
        String solution = ""; //Nouveau minimum à renvoyer
        int min = Integer.MAX_VALUE; //Minimum à trouver
        Set<String> keySet = sous_chaines.keySet(); //Liste des clés
        for (Iterator<String> iterator = keySet.iterator(); iterator.hasNext();) { //On parcourt les clés
            String next = iterator.next(); //Prochaine clé
            if(sous_chaines.get(next) < min && sous_chaines.get(next)!=-1){ //On trouve le minimum
                solution = next; //On change les éléments à renvoyer
                min = sous_chaines.get(next); //Nouveau minimum
            }
        }
        return solution;
    }
}