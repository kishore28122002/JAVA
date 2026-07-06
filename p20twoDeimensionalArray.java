import java.util.*;

public class p20twoDeimensionalArray{

    public static void main(String[] args){

        int[][] numbers =new int[3][3];

        Scanner scan = new Scanner(System.in); 

        System.out.println("Enter Input Numbers :");

        for(int i=0;i<3;i++){

           for(int j=0;j<3;j++){
                
                System.out.print("Elements Of ["+i+"] ["+j+"] Index:");

                numbers[i][j]=scan.nextInt();
           
           }

        }

        for(int i=0;i<3;i++){

           for(int j=0;j<3;j++){
                
                System.out.print(numbers[i][j]+"");
           
           }

           System.out.println();

        }
        
    }

} 

