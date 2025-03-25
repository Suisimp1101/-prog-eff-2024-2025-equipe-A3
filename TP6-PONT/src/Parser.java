package src;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Arrays;

public class Parser {

    public int n; // Nombre de randonneurs au total
    public int c; // Nombre de de randonneurs max sur le pont
    public int[] randonneurs; // Tableau avec la vitesse du randonneurs i


    public Parser(String fic){
        String filePath = fic;
        try (FileReader fileReader = new FileReader(filePath); BufferedReader bufferedReader = new BufferedReader(fileReader)) {
            String [] split = bufferedReader.readLine().split(" ");
            this.n = Integer.parseInt(split[0]);
            this.c = Integer.parseInt(split[1]);
            randonneurs = new int[n];
            String[] line = bufferedReader.readLine().split(" ");
            for (int i = 0 ; i < n ; i++){
                randonneurs[i] = Integer.parseInt(line[i]);
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
    public void printParser(){
        System.out.println("Nombre de randonneurs : " + n + " Nombre max randonneurs sur le pont : " + c);
        System.out.println("Tableau randonneurs : ");
        System.out.println(Arrays.toString(randonneurs));

    }
}
