package src;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Parser {
    private int n;
    private int k;
    private Rail[] rails;
    public Parser(String fic){
        String filePath = fic;
        try (FileReader fileReader = new FileReader(filePath);
             BufferedReader bufferedReader = new BufferedReader(fileReader)) {
                this.n = Integer.parseInt(bufferedReader.readLine());
                this.k = Integer.parseInt(bufferedReader.readLine());
                this.rails = new Rail[k];
                for(int i=0;i<k;i++){
                    rails[i] = convertStringToRail(bufferedReader.readLine(),i);
                }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    public Rail convertStringToRail(String line,int num){
        int i = 0;
        while(line.charAt(i)!=' '){
            i++; //Sert à trouver l'espace
        }
        int distance = Integer.parseInt(line.substring(0,i));
        int prix = Integer.parseInt(line.substring(i+1,line.length()));
        return new Rail(num, distance, prix);
    }
    public int getN() {
        return n;
    }
    public int getK() {
        return k;
    }
    public Rail[] getRails() {
        return rails;
    }
}