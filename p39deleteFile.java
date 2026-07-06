import java.io.*;

public class p39deleteFile{
    public static void main(String[] args){
        try{
            File file = new File("Hello.txt");
            if(file.delete()){
                System.out.println("File Deleted Succeessfully");
            }
            else{
                System.out.println("File is not Deleted");
            }
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
}