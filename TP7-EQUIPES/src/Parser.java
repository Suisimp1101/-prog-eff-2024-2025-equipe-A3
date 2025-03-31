package src;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Arrays;

public class Parser {
    public int[][] matrix;
    public int nbSommets, nbJoueurs, nbEquipes, nbArcs;

    public Parser(String filename) {
        String filePath = filename;
        try (FileReader fileReader = new FileReader(filePath); BufferedReader bufferedReader = new BufferedReader(fileReader)) {
            String[] split = bufferedReader.readLine().split(" ");
            nbSommets = Integer.parseInt(split[0]);
            nbJoueurs = Integer.parseInt(split[1]);
            nbEquipes = Integer.parseInt(split[2]);
            nbArcs = Integer.parseInt(split[3]);
            matrix = new int[nbSommets][nbSommets];
            initMatrix();
            for(int i = 0; i < nbArcs; i++) {
                split = bufferedReader.readLine().split(" ");
                int x = Integer.parseInt(split[0]);
                int y = Integer.parseInt(split[1]);
                int weight = Integer.parseInt(split[2]);
                matrix[x-1][y-1] = weight;
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    private void initMatrix() {
        for(int i = 0; i < nbSommets; i++) {
            Arrays.fill(matrix[i], Integer.MAX_VALUE);
        }
        for(int i = 0; i < nbSommets; i++) {
            matrix[i][i] = 0;
        }
    }

    private void printMatrix(int[][] tab) {
        for(int i = 0; i < tab.length; i++) {
            System.out.println(Arrays.toString(tab[i]));
        }
    }

    public void printParser() {
        System.out.println("Nombre de sommets : " + nbSommets + " Nombre de joueurs : " + nbJoueurs + " Nombre d'équipes : " + nbEquipes + " Nombre d'arcs : " + nbArcs);
        System.out.println("Matrice d'adjacence : ");
        printMatrix(matrix);
    }
}
