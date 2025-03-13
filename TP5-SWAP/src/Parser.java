package src;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class Parser {

    private int n; // Nombre de disques au total
    private int diminueCount; // Nombre de disques dont la taille diminue
    private int[][] augmente; // Tableau des disques dont la taille augmente. disque = [taille_avant,taille_après]
    private int[][] diminue; // Tableau des disques dont la taille diminue.

    public Parser(String fic){
        String filePath = fic;
        try (FileReader fileReader = new FileReader(filePath); BufferedReader bufferedReader = new BufferedReader(fileReader)) {
            
            this.n = Integer.parseInt(bufferedReader.readLine()); // On initialise n avec le nombre présent à la première ligne du fichier
            int[][] allDisks = new int[n][2];

            for (int i = 0 ; i < n ; i++){
                String[] line = bufferedReader.readLine().split(" ");
                if(Integer.parseInt(line[0])>Integer.parseInt(line[1])){
                    diminueCount++;
                }
                allDisks[i][0] = Integer.parseInt(line[0]);
                allDisks[i][1] = Integer.parseInt(line[1]);
            }
            this.diminue = new int[diminueCount][2];
            this.augmente = new int[n-diminueCount][2];

            int temp_d = 0;
            int temp_a = 0;

            for(int[] disk : allDisks){
                if(disk[0]>disk[1]){
                    diminue[temp_d] = disk;
                    temp_d ++;
                }else{
                    augmente[temp_a] = disk;
                    temp_a ++;
                }
            }

        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    public int getN(){
        return this.n;
    }

    public String[] to_string_arr(int[][] arr){
        String[] result = new String[arr.length];
        for(int i=0;i<arr.length;i++){
            result[i] = java.util.Arrays.toString(arr[i]);
        }
        return result;
    }

    public String toString(){
        return ("n : "+this.n+"\nAugmentent :\n"+java.util.Arrays.toString(to_string_arr(augmente))+"\nDiminiuent :\n"+java.util.Arrays.toString(to_string_arr(diminue)));
    }

    public void mergeIncreaseList(int[][] matrix){
        // Tri avec Comparator combiné
        Arrays.sort(matrix, (a, b) -> {
            if (a[0] != b[0]) {
                return Integer.compare(a[0], b[0]); // Tri croissant sur le premier élément
            } else {
                return Integer.compare(b[1], a[1]); // Tri décroissant sur le deuxième élément
            }
        });
    }
    public void mergeDecreaseList(int[][] matrix){
        Arrays.sort(matrix, (a, b) -> {
            if (a[1] != b[1]) {
                return Integer.compare(a[1], b[1]); // Tri croissant sur le premier élément
            } else {
                return Integer.compare(b[0], a[0]); // Tri décroissant sur le deuxième élément
            }
        });
    }

}
