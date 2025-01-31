package src;

public class Rail{

    private final int num;
    private final int distance;
    private final int prix;

    public Rail(int n,int dist , int p){
        num = n;
        distance = dist;
        prix = p;
    }

    public int getNum() {
        return num;
    }

    public int getDistance() {
        return distance;
    }

    public int getPrix() {
        return prix;
    }
}