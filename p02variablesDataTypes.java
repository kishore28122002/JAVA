public class p02variablesDataTypes{

        //Instance Variable
         int y;

        //Static Variable
         static int z =20;

    public static void main(String[] args){
 
         System.out.println("------------------------------------------");
         System.out.println("Variables");
         System.out.println("------------------------------------------");

         //Local Variables
         String name="kishore";
         System.out.println("Local Variable :"+ name);

        //Instance Variable
        p02variablesDataTypes obj =new p02variablesDataTypes();
        obj.y =30;
        System.out.println("Instance Variable :"+obj.y);

        //Static Variable
         System.out.println("Static Variable :"+ z);
         System.out.println("------------------------------------------");


        //DataTypescls

        System.out.println("DataTypes");
        System.out.println("------------------------------------------");

        //Integer DataType
        int age  = 23;
        System.out.println("Integer dataType :"+age);

        //string DataType
        String Uname  = "Kishore";
        System.out.println("String dataType :"+Uname);

        //float DataType
        float average  = 20.5f;
        System.out.println("Float dataType :"+average);

        //double DataType
        double height  = 6.75;
        System.out.println("Double dataType :"+height);

        //char DataType
        char grad  = 'O';
        System.out.println("Char dataType :"+grad);

        //Boolean DataType
        boolean result = true;
        System.out.println("Boolean dataType :"+result);

        //Final DataType
        final String user  = "Raman Kishore";
        System.out.println("Final dataType :"+user);
        System.out.println("------------------------------------------");

    }
}