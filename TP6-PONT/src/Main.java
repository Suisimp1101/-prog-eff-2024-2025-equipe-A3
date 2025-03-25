package src;

public class Main {
    public static void main(String[] args) {
        String sample = args[0];
        Parser p = new Parser(sample);
        //p.printParser();
        int res = Calculator.minTimeToCross(p.n,p.c,p.randonneurs);
        System.out.println(res);
    }
}
