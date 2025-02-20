package src;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Map;

public class Parser {

    private int n;
    private Map<String, Integer> sous_chaines;
    private String texte;

    public Parser(String fic){
        String filePath = fic;
        try (FileReader fileReader = new FileReader(filePath); BufferedReader bufferedReader = new BufferedReader(fileReader)) {
            String [] split = bufferedReader.readLine().split(" ");
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}