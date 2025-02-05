package src;

public class Main {
    public static void main(String[] args) {
        String sample = "sample/sample03.in";
        Parser parser = new Parser(sample);
        //afficher(parser);
        int[] result = Calculator.findCheapestPath(parser.getN(), parser.getK(), parser.getRails());
        // compléxité n carré pour cet algo
        Writer writer = new Writer(sample, result[parser.getN()-1]);
        writer.write();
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
