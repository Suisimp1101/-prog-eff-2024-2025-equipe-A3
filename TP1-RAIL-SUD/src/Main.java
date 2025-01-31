package src;

public class Main {
    public static void main(String[] args) {
        String sample = "sample01.ans";
        Parser parser = new Parser(sample);
        //int[] result = Calculator.findCheapestPath(parser.getN(),parser.getK(),parser.getRails());
        Rail[] rails = new Rail[2];
        rails[0] = new Rail(0, 2 , 4);
        rails[1] = new Rail(0, 6 , 10);
        int[] result = Calculator.findCheapestPath(10,2,rails);
        for (int i = 0; i < result.length; i++) {
            System.out.println(i+1 +" : " +result[i]);
        }
    }

}
