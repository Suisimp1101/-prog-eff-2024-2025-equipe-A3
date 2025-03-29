package src;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Parser p = new Parser("../sample/01.in");
        System.out.println(Arrays.toString(Calculator.to_string_arr(p.matrix)));
        System.out.println(Arrays.toString(Calculator.dijkstra(p.matrix, 4,p)));
    }
}
