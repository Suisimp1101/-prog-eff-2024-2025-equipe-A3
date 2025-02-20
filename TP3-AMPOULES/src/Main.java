package src;

public class Main {
    public static void main(String[] args) {
        String sample = args[0];
        Parser parser = new Parser(sample);
        affiche(parser);
        
    }

    public static void affiche(Parser p){
        System.out.println("ARETES");
        for(Arete a : p.getGraphe().aretes.values()){
            System.out.println(a.toString());
        }
        System.out.println("SOMMETS");
        for(Sommet s : p.getGraphe().sommets.values()){
            System.out.println(s.toString());
        }
    }

}