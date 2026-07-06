import java.io.*;

public class p37writeFile{
    public static void main(String[] args){
        try{
            FileWriter writer = new FileWriter("Hello.txt");
            writer.write("This is my First line \n");
            writer.write("This is my second line \n");
            writer.close();
            System.out.println("Successfully written");
        }
        catch(Exception e){
            System.out.println(e); 
        }
    }
}