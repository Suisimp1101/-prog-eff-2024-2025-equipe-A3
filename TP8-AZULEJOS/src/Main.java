package src;

// import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        String sample = args[0];
        Parser p = new Parser(sample);
        int n = 4;

        long[][] arriereNonTrié = p.haut; // par exemple dans 01.in : {{0,3,2},{1,2,3},{2,1,4},{3,2,3}}
        long[][] avantNonTrié = p.bas; // par exemple dans 01.in : {{0,2,2},{1,1,2},{2,2,1},{3,1,3}}

        //TODO : fonction de tri pour que chaque rangée que le parser envoie elle soit trié par prix puis par hauteur
        // tableaux triés par prix puis par hauteur
        long[][] arriereTrié = {{2,1,4},{1,2,3},{3,2,3},{0,3,2}}; // {indice, prix, hauteur}
        long[][] avantTrié = {{1,1,2},{3,1,3},{2,2,1},{0,2,2}};

        long[][] res = src.Calculator.solution(n,arriereTrié,avantTrié,arriereNonTrié,avantNonTrié);
        if (res == null){
            System.out.println("impossible");
        } else {
            for (int i = 0; i < res.length; i++) {
                for (int j = 0; j < res[i].length; j++) {
                    System.out.print(res[i][j] + " ");
                }
                System.out.println();
            }
        }
    }
}
