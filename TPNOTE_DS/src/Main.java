package src;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        String sample = args[0];
        Parser p = new Parser(sample);
        ArrayList<ArrayList<Integer>> res = Calculator.probleme1(p.order,p.altitude,p.graph);
        for(int i = 0;i<res.size();i++){
            for (int j = 0; j < res.get(i).size(); j++){
                System.out.print(res.get(i).get(j)+" ");
            }
            System.out.println();
        }
        /*ArrayList<ArrayList<Integer>> res2 = Calculator.probleme2(p.order, p.altitude, p.graph);
        for(int i = 0;i<res2.size();i++){
            for (int j = 0; j < res2.get(i).size(); j++){
                System.out.print(res2.get(i).get(j)+" ");
            }
            System.out.println();
        }*/
    }
}
