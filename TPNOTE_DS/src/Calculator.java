package src;

import java.util.ArrayList;

public class Calculator {
    public static ArrayList<ArrayList<Integer>> probleme1 (ArrayList<Integer> order, int[] altitudes , ArrayList<ArrayList<Integer>> graph){
        ArrayList<ArrayList<Integer>> result = new ArrayList<>();
        int nb_bus = 0;
        result.add(new ArrayList<>());
        result.get(0).add(nb_bus);
        for(int i=0;i<order.size();i++){
            if (altitudes[order.get(i)]!=-1){
                nb_bus++;
                result.get(0).set(0, nb_bus);
                result.add(new ArrayList<>());
                result.get(result.get(0).get(0)).add(order.get(i));
                altitudes[(int)order.get(i)] = -1;
                altitudes = aux_rec(order,altitudes,graph,(int)order.get(i),result);
            }
        }
        return result;        
    }

    public static int[] aux_rec(ArrayList<Integer> order, int[] altitudes , ArrayList<ArrayList<Integer>> graph,int i, ArrayList<ArrayList<Integer>> result){
        int max = -1;
        for(int j = 0; j<graph.get(i).size();j++){
            if(altitudes[graph.get(i).get(j)]!=-1){
                max = graph.get(i).get(j);
                break;
            }
        }
        if (max != -1){
            result.get(result.get(0).get(0)).add(max);
            altitudes[max] = -1;
            return aux_rec(order,altitudes,graph,max,result);
        }else{
            return altitudes;
        }
    }

    public static ArrayList<ArrayList<Integer>> probleme2(ArrayList<Integer> order, int[] altitudes , ArrayList<ArrayList<Integer>> graph){
        ArrayList<ArrayList<Integer>> result = new ArrayList<>();
        int taille_max = 0;
        result.add(new ArrayList<>());
        result.get(0).add(taille_max);
        ArrayList<ArrayList<Integer>> tmp = new ArrayList<>();
        ArrayList<ArrayList<Integer>> tmp2;
        for(int i=0;i<order.size();i++){
            int max = 1;
            tmp.add(new ArrayList<>());
            tmp.get(0).add(max);
            tmp.add(new ArrayList<>());
            tmp.get(1).add(i);
            tmp2 = aux_rec2(order,graph,tmp,i,0);
            if(tmp2.get(0).get(0)>max){
                result = tmp2;
            }
        }
        return result;
    }

    public static ArrayList<ArrayList<Integer>> aux_rec2(ArrayList<Integer> order,ArrayList<ArrayList<Integer>> graph,ArrayList<ArrayList<Integer>> tmp, int i, int max){
        ArrayList<ArrayList<Integer>> result = new ArrayList<>();  
        result.add(new ArrayList<>());
        result.get(0).add(max);
        result.add(new ArrayList<>());
        ArrayList<ArrayList<Integer>> tmp2;
        for(int j = 0; j<graph.get(i).size();j++){
            tmp.get(0).set(0,tmp.get(0).get(0)+1);
            tmp.get(1).add(graph.get(i).get(j));
            tmp2 = aux_rec2(order,graph,tmp,graph.get(i).get(j), max);
            if(tmp.get(0).get(0) > max){
                result = tmp2;
            }
        }
        return result;
    }
}