import java.io.*;

public class p35createFile{
    public static void main(String[] args){
        try{
            File file = new File("Hello.txt");
            if(file.createNewFile()){
                System.out.println("Successfully Created");
            }
            else{
                System.out.println("Error Occured");
            }
        }
        catch(Exception e){
            System.out.println(e);
        }
    }
}