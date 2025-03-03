package src;

public class Main {
    public static void main(String[] args) {
        String sample = args[0];
        Parser parser = new Parser(sample);
        //affiche(parser);
        String[] solution = Calculator.findShortest(parser.getN(),parser.getSousChaines(),parser.getTexte());
        System.out.println(solution[0] + " " + solution[1]);
        int n = solution[2].length() / 80;
        int r = solution[2].length() % 80;
        for (int i = 0 ; i<n ; i++){
            System.out.println(solution[2].substring(i*80,(i+1)*80));
        }
        System.out.print(solution[2].substring(solution[2].length()-r));
        System.out.println("#"); //Que dans secret1
    }

    public static void affiche(Parser p){
        System.out.println(p.toString());
    }

}
