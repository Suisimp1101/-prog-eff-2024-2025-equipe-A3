package src;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Parser p = new Parser("../sample/01.in");
        Calculator c = new Calculator(p);
        System.out.println(Arrays.toString(c.to_string_arr(p.matrix)));
        System.out.println(Arrays.toString(c.dijkstra(p.matrix, 4)));
    }
}
