package src;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class Parser {
    public int nbVille,nbRoutes;
    public int[] altitude;
    public ArrayList<Integer> order = new ArrayList<>();
    public ArrayList<ArrayList<Integer>> graph = new ArrayList<>();

    public Parser(String filename) {
        String filePath = filename;
        try (FileReader fileReader = new FileReader(filePath); BufferedReader bufferedReader = new BufferedReader(fileReader)) {
            String[] split = bufferedReader.readLine().split(" ");
            nbVille = Integer.parseInt(split[0]);
            nbRoutes = Integer.parseInt(split[1]);
            altitude = new int[nbVille];
            for(int i = 0; i < nbVille; i++)
            {
                split = bufferedReader.readLine().split(" ");
                altitude[i] = Integer.parseInt(split[0]);
                graph.add(new ArrayList<>());
            }
            for(int i = 0; i < nbRoutes; i++)
            {
                split = bufferedReader.readLine().split(" ");
                int ville1 = Integer.parseInt(split[0]);
                int ville2 = Integer.parseInt(split[1]);
                if(altitude[ville1] > altitude[ville2])
                    graph.get(ville1).add(ville2);
                else if (altitude[ville1] < altitude[ville2])
                    graph.get(ville2).add(ville1);
            }
            for(int i = 0; i < nbVille; i++)
            {
                graph.get(i).sort((a,b) -> {
                    return altitude[b] - altitude[a]; // tri par ordre décroissant d'altitude
                });
                order.add(i); // on initialise order tel que order[i] = i
            }
            order.sort((a,b) -> {
                return altitude[b] - altitude[a]; // tri par ordre décroissant d'altitude
            });
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}
