package src;

// import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        //String sample = args[0];
        //TODO : fix le parser pour qu'il renvoie quelque chose de la forme { {0,3, 2},{1,2,3},{2,1,4},{3,2,3} } pour chaque rangée
        //Parser p = new Parser(sample);
        int n = 4;
        // exemple de l'énoncé :
        // tableau non trié (ce que le parser va renvoyé
        //TODO : fonciton de tri pour que chaque rangée que le parser envoie elle soit trié par prix puis par hauteur
        long[][] arriereTrié = {   {2,1,4}, {1,2,3}, {3,2,3}, {0,3, 2}}; // {indice , prix , hauteur}
        long[][] avantTrié = {  {1,1,2},{3,1,3}, {2,2,1}, {0,2, 2}};
        // tableau trié par prix puis par hauteur
        long[][] arriereNonTrié = {   {0,3, 2},{1,2,3},{2,1,4},  {3,2,3} };
        long[][] avantNonTrié = { {0,2, 2}, {1,1,2}, {2,2,1},{3,1,3}};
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
