package src;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Parser {

    private int n; // nb de lampe
    private int b; // nb de bouton
    private Graphe graphe;

    public Parser(String fic){
        String filePath = fic;
        try (FileReader fileReader = new FileReader(filePath);
             BufferedReader bufferedReader = new BufferedReader(fileReader)) {
            String [] split = bufferedReader.readLine().split(" ");
            this.n = Integer.parseInt(split[0]);
            this.b = Integer.parseInt(split[1]);

            int[] couleurLampes = convertRGB(bufferedReader.readLine());
            graphe = new Graphe(b,n,couleurLampes);
            for (int i = 0 ; i < b ; i++){
                String[] line = bufferedReader.readLine().split(" ");
                Sommet tmp = graphe.insererSommet(i);
                for(int j = 0; j< Integer.parseInt(line[0]); j++){
                    int tmpLampe = Integer.parseInt(line[j]);
                    graphe.insererArete(tmpLampe,tmp  );
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    private int[] convertRGB ( String lampes){
        int[] couleurLampes = new int[n];
        for (int i = 0 ; i < n ; i++){
            switch (lampes.charAt(i)){
                case 'R' : couleurLampes[i] = 0; break;
                case 'G' : couleurLampes[i] = 1; break;
                default: couleurLampes[i] = 2; break;
            }
        }
        return couleurLampes;
    }

    public int getB() {
        return b;
    }

    public int getN() {
        return n;
    }
    public Graphe getGraphe(){
        return graphe;
    }
}