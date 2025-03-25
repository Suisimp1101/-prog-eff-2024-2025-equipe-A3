package src;

import java.util.Arrays;

public class Calculator {
    public static int minTimeToCross(int n, int c, int[] times) {
        Arrays.sort(times);
        int totalTime = 0;
        while (n > c) {
            if (2 * times[1] > times[0] + times[n - 1]) {
                totalTime += 2 * times[0] + times[n - 1] + times[n - 2];
            } else {
                totalTime += 2 * times[1] + times[0] + times[n - 1];
            }
            n -= c;
        }
        return totalTime + times[n - 1];
    }
}
