package src;

public class Main {
    public static void main(String[] args) {
        String sample = args[0];
        Parser p = new Parser(sample);
        //System.out.println(p.toString());
        p.mergeDecreaseList(p.diminue);
        p.mergeIncreaseList(p.augmente);
        //System.out.println(p.toString());
        int res = Calculator.formatcalcul( p.n - p.diminueCount  , p.augmente,p.diminueCount , p.diminue);
        System.out.println(res);
    }
}
