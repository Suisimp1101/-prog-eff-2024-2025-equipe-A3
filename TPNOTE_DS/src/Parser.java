package src;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class Parser {
    public int nbVille,nbRoutes;
    public int[] altitude, order;
    public ArrayList<ArrayList<Integer>> graph;

    public Parser(String filename) {
        String filePath = filename;
        try (FileReader fileReader = new FileReader(filePath); BufferedReader bufferedReader = new BufferedReader(fileReader)) {
            String[] split = bufferedReader.readLine().split(" ");
            nbVille = Integer.parseInt(split[0]);
            nbRoutes = Integer.parseInt(split[1]);
            altitude = new int[nbVille];
            order = new int[nbVille];
            for(int i = 0; i < nbVille; i++)
            {
                split = bufferedReader.readLine().split(" ");
                altitude[i] = Integer.parseInt(split[0]);
            }
            graph = new ArrayList<>();
            for(int i = 0; i < nbRoutes; i++)
            {
                split = bufferedReader.readLine().split(" ");
                graph[]
            }

        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}
