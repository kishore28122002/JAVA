import java.io.*;
import java.util.*;

public class p40compaindFileHandling{
    public static final String filename = "Acc.txt";

    static void createFile(){
        try {
            File file = new File(filename);
            if(file.createNewFile()){
                System.out.println("File Created Successfully");
            }
            else{
                System.out.println("File Didn't Created");
            }
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
    }

    static void addTransaction(String data){
        try{
            FileWriter fw = new FileWriter(filename, true);
            fw.write(data+"\n");
            fw.close();
            System.out.println("Transaction Add Succeessfully");
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
    }

    static void readTransaction(){
        try{
            FileReader f = new FileReader(filename);
             Scanner sc = new Scanner(f);

            String line;
            while(sc.hasNextLine()){
                line = sc.nextLine();
                System.out.println(line);
            }
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
    }

    static void clearTransaction(){
        try{
            FileWriter fw = new FileWriter(filename);
            fw.write("");
            fw.close();
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
    }

    static void deleteFile(){
        File f = new File(filename);
        if(f.delete()){
            System.out.println("File Deleted Successfully");
        }
        else{
            System.out.println("Can't Delete");
        }
    }
    
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        while(true){
            System.out.println("Enter Choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch(choice){
                case 1:
                    System.out.println("Account Holder Name: ");
                    String name = sc.nextLine();
                    System.out.println("Enter Amount: ");
                    double amount = sc.nextDouble();
                    sc.nextLine();
                    System.out.println("Enter Method");
                    String method = sc.nextLine();

                    String data = "Name: "+name+"| Amount: "+amount+"| Type: "+method;
                    addTransaction(data);
                    break;
                case 2:
                    readTransaction();
                    break;
                case 3:
                    clearTransaction();
                    break;
                case 4:
                    deleteFile();
                    break;
                case 5:
                    System.exit(0);
            }
        }
    }
} 