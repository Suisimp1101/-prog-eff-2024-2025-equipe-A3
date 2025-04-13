package src;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Parser {
    public long[][] haut;
    public long[][] bas;
    public int nbAzul;

    public Parser(String filename) {
        String filePath = filename;
        try (FileReader fileReader = new FileReader(filePath); BufferedReader bufferedReader = new BufferedReader(fileReader)) {
            String[] split = bufferedReader.readLine().split(" ");
            nbAzul = Integer.parseInt(split[0]);
            haut = new long[nbAzul][];
            bas = new long[nbAzul][];

            String[] splitP, splitH;
            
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
            azul[0] = j; 
            azul[1] = Long.parseLong(splitP[j]);
            azul[2] = Long.parseLong(splitH[j]); 
            range[j] = azul;  
        } 
    }

    public void printParser() {
        System.out.println("haut :");
        for(int i = 0; i < haut.length; i++){
            System.out.println("Azulejo no." + haut[i][0] + ": prix = " + haut[i][1] + " ; hauteur = " + haut[i][2]);
        }
        System.out.println("bas :");
        for(int i = 0; i < haut.length; i++){
            System.out.println("Azulejo no." + bas[i][0] + ": prix = " + bas[i][1] + " ; hauteur = " + bas[i][2]);
        }
    }
}
