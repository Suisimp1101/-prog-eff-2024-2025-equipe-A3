package src;

// import java.util.Arrays;

public class Main {

    public static void main(String[] args) {
        String sample = args[0];
        Parser p = new Parser(sample);
        //p.printParser();
        int n = p.nbAzul;

        long[][] arriereNonTrié = p.haut; // par exemple dans 01.in : {{0,3,2},{1,2,3},{2,1,4},{3,2,3}}
        long[][] avantNonTrié = p.bas; // par exemple dans 01.in : {{0,2,2},{1,1,2},{2,2,1},{3,1,3}}

        // tableaux triés par prix puis par hauteur
        //long[][] arriereTrié = {{2,1,4},{1,2,3},{3,2,3},{0,3,2}}; // {indice, prix, hauteur}
        //long[][] avantTrié = {{1,1,2},{3,1,3},{2,2,1},{0,2,2}};
        long[][] arriereTrié = arriereNonTrié.clone();
        long[][] avantTrié = avantNonTrié.clone();
        Calculator.triRapideParPrix(arriereTrié, 0, arriereTrié.length-1);
        Calculator.triRapideParPrix(avantTrié, 0, avantTrié.length-1);

        long[][] res = src.Calculator.solution(n,arriereTrié,avantTrié,arriereNonTrié,avantNonTrié);
        if (res == null){
            System.out.println("impossible");
        } else {
            for (int i = 0; i < res.length; i++) {
                for (int j = 0; j < res[i].length-1; j++) {
                    System.out.print(res[i][j] + " ");
                }
                System.out.print(res[i][res[i].length-1]);
                System.out.println();
            }
        }
    }
}
