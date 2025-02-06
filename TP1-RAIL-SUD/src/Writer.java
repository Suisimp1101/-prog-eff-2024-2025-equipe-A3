package src;
import java.io.FileWriter;
import java.io.IOException;

public class Writer{
    private String path;
    private String res;

    public Writer(String path, int res){
        String sortie = path.substring(0,path.length()-2);
        this.path = sortie+"out";
        if(res == Integer.MAX_VALUE) {
            this.res = "-\n";
        } else {
            this.res = Integer.toString(res) + "\n";
        }
    }

    public void write(){
        try(FileWriter writer = new FileWriter(this.path)){
            writer.write(this.res);
        }catch(IOException e){
            System.out.println("Une erreur s'est produite");
        }
    }
}