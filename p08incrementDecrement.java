public class p08incrementDecrement{
    public static void main(String[] agrs){
        
        int a =10;
        System.out.println("a----->"+a);

        System.out.println("Post-Increment");
        a++;
        System.out.println("Post-Increment  a++ ----->" + a);

        System.out.println("Pre-Increment");
        ++a;
        System.out.println("Pre-Increment ++a ----->" + a);

        System.out.println("Post-Decrement");
        a--;
        System.out.println("Post-Decrement  a--  ----->" + a);

        System.out.println("Pre-Decrement");
        --a;
        System.out.println("Pre-Decrement --a ----->" + a);
    
    }
}