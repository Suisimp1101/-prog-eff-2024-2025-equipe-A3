package src;

import java.util.Arrays;

import static java.lang.Math.min;

public class Calculator {
    public static int[] findCheapestPath(int n , int k ,Rail[] rails){
        int[] cheapest = new int[n];
        Arrays.fill(cheapest, -1);
        int index = 0;
        //int maxDistRail = rails[rails.length-1].distance;
        if(rails[index].getDistance() == 1){
            cheapest[index] = rails[index].getPrix();
            index++;
        }
        for (int i = 1; i < n; i++){
            int minCurrPrice = Integer.MAX_VALUE;
            int leftIndex = 0;
            int rightIndex = i-1;
            while(leftIndex <= rightIndex){
                if(cheapest[leftIndex] != -1 && cheapest[rightIndex] != -1){
                    if (cheapest[leftIndex] + cheapest[rightIndex] < minCurrPrice){
                        minCurrPrice = cheapest[leftIndex] + cheapest[rightIndex];
                    }
                }
                leftIndex++;
                rightIndex--;
            }
            if(index < k && rails[index].getDistance() == i+1){
                cheapest[i] = min(minCurrPrice,rails[index].getPrix());
                index++;
            } else {
                if (minCurrPrice == Integer.MAX_VALUE){
                    cheapest[i] = -1;
                } else {
                    cheapest[i] = minCurrPrice;
                }
            }
        }
        return cheapest;
    }
}
