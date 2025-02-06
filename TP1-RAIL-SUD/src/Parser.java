package src;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Arrays;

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
                    this.rails[i] = convertStringToRail(bufferedReader.readLine(),i);
                }
                this.rails = mergeSort(this.rails);
                this.k = rails.length;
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
        int prix = Integer.parseInt(line.substring(i+1));
        return new Rail(num, distance, prix);
    }

    private static Rail[] merge(Rail[] new_array_1, Rail[] new_array_2) {
    
        int i = 0, j = 0, k = 0, count = 0;

        Rail[] array = new Rail[new_array_1.length + new_array_2.length];

        while (i < new_array_1.length && j < new_array_2.length) {  

            if (new_array_1[i].getDistance() < new_array_2[j].getDistance()) {
                array[k++] = new_array_1[i++];
                count++;
            } else if(new_array_1[i].getDistance() == new_array_2[j].getDistance()){
                
                if(new_array_1[i].getPrix() < new_array_2[j].getPrix()){
                    array[k++] = new_array_1[i++];
                    j++;
                    count++;
                }else{
                    array[k++] = new_array_2[j++];
                    i++;
                    count++;
                }

            } else {
                array[k++] = new_array_2[j++];
                count++;
            }
        }

        while (i < new_array_1.length) {
            array[k++] = new_array_1[i++];
            count++;
        }

        while (j < new_array_2.length) {
            array[k++] = new_array_2[j++];
            count++;
        }

        return Arrays.copyOfRange(array, 0, count);

    }

    private static Rail[] mergeSort(Rail[] array) { 
        
        if (array.length < 2) {  
            return array;
        }

        int middle = array.length / 2;  

        Rail[] new_array_1 = new Rail[middle]; 
        Rail[] new_array_2 = new Rail[array.length - middle]; 

        for (int i = 0; i < middle; i++) { 
            new_array_1[i] = array[i];
        }

        for (int i = middle; i < array.length ; i++) { 
            new_array_2[i - middle] = array[i];
        }

        Rail[] new_array_3 = mergeSort(new_array_1); 
        Rail[] new_array_4 = mergeSort(new_array_2); 

        return merge(new_array_3, new_array_4); 
    }

}