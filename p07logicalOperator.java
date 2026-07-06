 public class p07logicalOperator{
    public static void main(String[] args){
        System.out.println("Logical Operator");

        //Logical AND
        System.out.println("Logical AND (&&) Operator");
        int age =19;
        if(age>18 && age<20){
            System.out.println(" Your Age Is Valid");
        }
        else{
            System.out.println("Your Age Is Not Valid");
        }


        //Logical OR
        System.out.println("Logical OR (||) Operator"); 

        String userName ="kishore";
        int password =123;

        if(userName=="kishore" || password==1234){
            System.out.println("One Or Both condition True");
        }
        


        //Logical NOT
        System.out.println("Logical NOT (!) Operator");
        int num=10;
        if(!(num==20)){
            System.out.println("Num vaue Not Equal To 20");
        }

    }
 }