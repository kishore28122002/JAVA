import java.io.*;
import java.util.*;

public class p38readFile{
    public static void main(String[] args){
        try{
            File file = new File("Hello.txt");
            Scanner sc = new Scanner(file);

            // String line;
            while(sc.hasNextLine()){
                System.out.println(sc.nextLine());
            // while((line = sc.hasNextLine()) != null){
            //     System.out.println(line.nextLine());
            }
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
}