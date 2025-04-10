package src;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Arrays;

public class Parser {
    public long[][] haut;
    public long[][] bas;
    public int nbAzul;

    public Parser(String filename) {
        String filePath = filename;
        try (FileReader fileReader = new FileReader(filePath); BufferedReader bufferedReader = new BufferedReader(fileReader)) {
            String[] split = bufferedReader.readLine().split(" ");
            nbAzul = Integer.parseInt(split[0]);
            haut = new long[nbAzul];
            bas = new long[nbAzul];

            
            splitP = bufferedReader.readLine().split(" ");
            splitH = bufferedReader.readLine().split(" ");
            initMatrix(haut, splitP, splitH);

            splitP = bufferedReader.readLine().split(" ");
            splitH = bufferedReader.readLine().split(" ");
            initMatrix(bas, splitP, splitH);

        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    public void initMatrix(long[][] range, String[] splitP, String[] splitH){
        for(int j = 0; j < nbAzul; j++){
            long[] azul = new long[3];
            azul[0] = j+1; 
            azul[1] = price;
            azul[2] = height; 
            range[j] = azul;  
        } 
    }

    public void printParser() {
        for(int i = 0; i < haut.length; i++){
            System.out.println("Azulejo no." + haut[i][0] + ": prix = " + haut[i][1] + " ; hauteur = " + haut[i][2]);
        }
    }
}
