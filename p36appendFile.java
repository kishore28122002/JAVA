import java.io.*;

public class p36appendFile{
    public static void main(String[] args){
        try{
            File f = new File("Hello.txt");
            FileWriter fw  = new FileWriter(f, true);
            fw.write("This is my Third Line");
            fw.close();
            System.out.println("File Appended Successfully");
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
}
