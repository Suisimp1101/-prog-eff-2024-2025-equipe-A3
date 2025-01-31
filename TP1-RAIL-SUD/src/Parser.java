package src;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Parser {

    private final int n;
    private final int k;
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

    private void quickSort(int rails[], int begin, int end) {
        if (begin < end) {
            int partitionIndex = partition(rails, begin, end);

            quickSort(rails, begin, partitionIndex-1);
            quickSort(rails, partitionIndex+1, end);
        }
    }

    private int partition(int rails[], int begin, int end) {
        int pivot = rails[end].getDistance();
        int i = (begin-1);

        for (int j = begin; j < end; j++) {
            if (rails[j].getDistance() <= pivot) {
                i++;

                int swapTemp = rails[i].getDistance();
                rails[i].getDistance() = rails[j].getDistance();
                rails[j].getDistance() = swapTemp;
            }
        }

        int swapTemp = rails[i+1].getDistance();
        rails[i+1].getDistance() = rails[end].getDistance();
        rails[end].getDistance() = swapTemp;

        return i+1;
    }
}