package src;

public class Main {
    public static void main(String[] args) {
        String sample = args[0];
        Parser parser = new Parser(sample);
        //affiche(parser);
        String[] solution = Calculator.findShortest(parser.getN(),parser.getSousChaines(),parser.getTexte());
        if(solution[0].equals("")){
            System.out.println("Impossible");
        } else {
            System.out.println(solution[0] + " " + solution[1]);
            System.out.println(solution[2]);
        }
    }

    public static void affiche(Parser p){
        System.out.println(p.toString());
    }

}
