
public class p05assignementOperator{
    public static void main(String[] args){

    int a=10;

        System.out.println("Assignement Operator");

        System.out.println("+= operator:");
        System.out.println("a+=2 ----> a=a+2 ----> a=10+2 -----> "+(a+=2));
        
        System.out.println("-= operator:");
        System.out.println("a-=2 ----> a=a-2 ----> a=12-2 ----->"+(a-=2));
        
        System.out.println("*= operator:");
        System.out.println("a*=2 ----> a=a*2 ----> a=10*2 ----->"+(a*=2));

        System.out.println("/= operator:");
        System.out.println("a/=2 ----> a=a/2 ----> a=10/2 ----->"+(a/=2));

        System.out.println("%= operator:");
        System.out.println("a%=2 ----> a=a%2 ----> a=10%2 -----> "+(a%=2));

    }
}
