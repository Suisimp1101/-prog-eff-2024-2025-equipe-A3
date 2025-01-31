package src;

public class Main {
    public static void main(String[] args) {
        String sample = "sample/sample01.in";
        Parser parser = new Parser(sample);
        afficher(parser);
        //int[] result = Calculator.findCheapestPath(parser.getN(),parser.getK(),parser.getRails());
        Rail[] rails = new Rail[2];
        rails[0] = new Rail(0, 2 , 4);
        rails[1] = new Rail(0, 6 , 10);
        int[] result = Calculator.findCheapestPath(10,2,rails);
        for (int i = 0; i < result.length; i++) {
            //System.out.println(i+1 +" : " +result[i]);
        }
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
