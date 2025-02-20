package src;

public class Main {
    public static void main(String[] args) {
        String sample = args[0];
        Parser parser = new Parser(sample);
        affiche(parser);
    }

    public static void affiche(Parser p){
        System.out.println("AFFICHAGE PAR DEFAUT");
    }

}
