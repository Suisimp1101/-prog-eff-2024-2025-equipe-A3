package src;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class Parser {

    private int n;
    private Map<String, Integer> sous_chaines;
    private String texte;

    public Parser(String fic){
        String filePath = fic;
        try (FileReader fileReader = new FileReader(filePath); BufferedReader bufferedReader = new BufferedReader(fileReader)) {
            
            this.n = Integer.parseInt(bufferedReader.readLine()); // On initialise n avec le nombre présent à la première ligne du fichier
            this.sous_chaines = new HashMap<>(n);

            for (int i = 0 ; i < n ; i++){ //On remplit la Hashmap
                String souschaine = bufferedReader.readLine();
                while(souschaine.charAt(souschaine.length() - 1)!='#'){
                    souschaine += bufferedReader.readLine();
                }
                sous_chaines.put((souschaine.substring(0, souschaine.length() - 1)), -1);
            }

            String derniereLigne;
            this.texte = "";
            while((derniereLigne = bufferedReader.readLine()) != null){ //On remplit le texte
                this.texte = texte.concat(derniereLigne);
            }
            this.texte = texte.substring(0, texte.length() - 1); //On enlève le # (Pas forcément nécessaire)
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    public int getN(){
        return this.n;
    }
    public Map<String, Integer> getSousChaines(){
        return this.sous_chaines;
    }
    public String getTexte(){
        return this.texte;
    }

    public String toString(){
        return ("n : "+this.n+"\nSous-chaines : "+this.sous_chaines.toString()+"\nTexte : "+this.texte+"\n");
    }
}