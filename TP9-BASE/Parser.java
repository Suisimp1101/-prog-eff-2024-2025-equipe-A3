package src;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Parser {
    public long m;
    public long k;

    public Parser(String filename) {
        String filePath = filename;
        try (FileReader fileReader = new FileReader(filePath); BufferedReader bufferedReader = new BufferedReader(fileReader)) {
            String[] split = bufferedReader.readLine().split(" ");
            m = Integer.parseInt(split[0]);
            k = Integer.parseInt(split[1]);
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    public void printParser() {
        System.out.println("m : " + m + " \nk : " + k );
    }
}
