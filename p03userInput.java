import java.util.*;

public class p03userInput{

    public static void main(String[] args){

        Scanner scan =new Scanner(System.in);

        System.out.println("----------------------------------------");
        System.out.println("Integer Input:");
        System.out.println("Enter Your age :");
        int age = scan.nextInt();
        System.out.println("user Age is :"+age);
        System.out.println("----------------------------------------");

        System.out.println("----------------------------------------");
        scan.nextLine();
        System.out.println("String Input :");
        System.out.println("Enter Your name :");
        String name = scan.nextLine();
        System.out.println("user name is :"+name);
        System.out.println("----------------------------------------");

        System.out.println("----------------------------------------");
        System.out.println("Float Input:");
        System.out.println("Enter Your Weight :");
        float weight = scan.nextFloat();
        System.out.println("user weight is :"+weight);
        System.out.println("----------------------------------------");

        System.out.println("----------------------------------------");
        System.out.println("Double Input:");
        System.out.println("Enter Your height :");
        double height = scan.nextDouble();
        System.out.println("user height is :"+height);
        System.out.println("----------------------------------------");

        System.out.println("----------------------------------------");
        System.out.println("Boolean Input:");
        System.out.println("Enter Your Result :");
        boolean result = scan.nextBoolean();
        System.out.println("user Result is :"+result);
        System.out.println("----------------------------------------");

        System.out.println("----------------------------------------");
        System.out.println("Char Input:");
        System.out.println("Enter Your Grade :");
        char grade = scan.next().charAt(0); 
        System.out.println("user Grade is :"+grade);
        System.out.println("----------------------------------------");

    }

}
