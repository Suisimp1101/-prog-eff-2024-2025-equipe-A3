package src;

// import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        String sample = args[0];
        Parser p = new Parser(sample);
        //System.out.println(Arrays.toString(Calculator.to_string_arr(p.matrix)));
        //System.out.println(Arrays.toString(Calculator.dijkstra(p.matrix, 4,p)));
        long[] distFromReferee = Calculator.dijkstra(p.matrix,p.nbJoueurs, p);
        long[] distToReferee = Calculator.dijkstra(Calculator.symetrique(p.matrix),p.nbJoueurs, p);
        //System.out.println("Distances vers l'arbitre : " + Arrays.toString(distToReferee));
        //System.out.println("Distances depuis l'arbitre : " + Arrays.toString(distFromReferee));
        System.out.println(Calculator.minCostMessages(distToReferee, distFromReferee, p.nbEquipes, p));
    }
}
