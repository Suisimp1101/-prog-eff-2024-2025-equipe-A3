package src;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Parser {

    private int n;
    private int k;

    public Parser(String fic){
        String filePath = fic;
        try (FileReader fileReader = new FileReader(filePath);
             BufferedReader bufferedReader = new BufferedReader(fileReader)) {
                this.n = Integer.parseInt(bufferedReader.readLine());
                this.k = Integer.parseInt(bufferedReader.readLine());
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    public int getK() {
        return k;
    }

    public int getN() {
        return n;
    }
}