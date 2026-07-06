public class p15jumpStatement{
    public static void main(String[]args){
  
    int num []={1,2,3,4,5,6,7,8,9,10};

    for(int number:num ){
      if(number==4){
        continue;
      }

      if(number == 8){
        break;
      }
         System.out.println(number);
    }

     }
}

    // System.out.println("Break ----->4");
    // for (int i = 1; i <= 10; i++) {
    //   if (i == 4) {
    //     break;
    //   }
    //   System.out.println(i);

    //     }
    // System.out.println("--------------------------");
    
    // System.out.println("Continue ----> 4");
    //  for (int i = 1; i <= 5; i++) {
    //   if (i == 4) {
    //     continue;
    //   }
    //   System.out.println(i);
    // }  
