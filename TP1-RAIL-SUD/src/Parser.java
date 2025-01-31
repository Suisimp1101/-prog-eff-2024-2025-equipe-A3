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
                quickSort(rails, 0, k);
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

    public Rail[] getRails() {
        return rails;
    }

    private Rail convertStringToRail(String line, int num){
        int i = 0;
        while(line.charAt(i)!=' '){
            i++; //Sert à trouver l'espace
        }
        int distance = Integer.parseInt(line.substring(0,i));
        int prix = Integer.parseInt(line.substring(line.length()-i));
        return new Rail(num, distance, prix);
    }

    private void quickSort(Rail rails[], int begin, int end) {
        if (begin < end) {
            int partitionIndex = partition(rails, begin, end);

            quickSort(rails, begin, partitionIndex-1);
            quickSort(rails, partitionIndex+1, end);
        }
    }

    private int partition(Rail rails[], int begin, int end) {
        int pivot = rails[end].getDistance();
        int i = (begin-1);

        for (int j = begin; j < end; j++) {
            if (rails[j].getDistance() <= pivot) {
                i++;

                Rail swapTemp = rails[i];
                rails[i] = rails[j];
                rails[j] = swapTemp;
            }
        }

        Rail swapTemp = rails[i+1];
        rails[i+1] = rails[end];
        rails[end] = swapTemp;

        return i+1;
    }
}