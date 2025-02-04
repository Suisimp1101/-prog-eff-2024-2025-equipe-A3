package src;

public class Main {
    public static void main(String[] args) {
        String sample = "sample/sample01.in";
        Parser parser = new Parser(sample);
        //afficher(parser);
        int[] result = Calculator.findCheapestPath(parser.getN(), parser.getK(), parser.getRails());
        // compléxité n carré pour cet algo
        System.out.println(result[parser.getN()-1]); // affiche le resultat attendu ( -1 si il n'y en a pas )
    }
        
    static void afficher(Parser parser){
        System.out.println("n :"+parser.getN());
        System.out.println("k :"+parser.getK());
        Rail[] rails = parser.getRails();
        for(int i = 0 ; i<parser.getK();i++){
            System.out.print("NumRail :" + rails[i].getNum());
            System.out.print(" - DistanceRail :" + rails[i].getDistance());
            System.out.println(" - PrixRail :" + rails[i].getPrix());
        }
    }

}
