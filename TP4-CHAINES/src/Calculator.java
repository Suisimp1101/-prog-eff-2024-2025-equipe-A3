package src;

import static java.lang.Integer.min;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;


public class Calculator {
    public static String[] findShortest (int n , Map<String,Integer> sous_chaines , String texte){
        int compteur = 0;
        int max = 0;
        int min = 0;
        String minstring="";
        int tailleSolution = Integer.MAX_VALUE;
        int indiceSolution = 0;
        for(int i = 0 ; i< texte.length() ; i++){
            Set<String> keySet = sous_chaines.keySet();
            for (Iterator<String> iterator = keySet.iterator(); iterator.hasNext();) {
                String next = iterator.next();
                if (i+next.length()-1<=texte.length()-1){
                    if(next.equals(texte.substring(i,i+next.length()))){
                        if(sous_chaines.get(next)==-1){
                            compteur++;
                        }
                        sous_chaines.replace(next,i);
                        if(i+next.length() > max){
                            max = i+next.length();
                        }
                        if(next.equals(minstring)){
                            minstring = getMin(sous_chaines);
                            min = sous_chaines.get(minstring);
                        }
                        if(compteur == n){
                            tailleSolution = min(tailleSolution,max-min);
                            indiceSolution = min;
                        }
                    }
                }
            }
        }
        String[] solution = {"","",""};
        if(tailleSolution != Integer.MAX_VALUE){
            solution[0] = String.valueOf(tailleSolution);
            solution[1] = String.valueOf(indiceSolution);
            solution[2] = texte.substring(indiceSolution,indiceSolution+tailleSolution);
        }
        return(solution);
    }

    public static String getMin(Map<String,Integer> sous_chaines){
        String solution = "";
        int min = Integer.MAX_VALUE;
        Set<String> keySet = sous_chaines.keySet();
        for (Iterator<String> iterator = keySet.iterator(); iterator.hasNext();) {
            String next = iterator.next();
            if(sous_chaines.get(next) < min){
                solution = next;
                min = sous_chaines.get(next);
            }
        }
        return solution;
    }
}