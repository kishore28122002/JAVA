public class p18paraFunction{


    void addition(int a, int b){
        int c = a+ b;
        System.out.println("addition of A+B="+c);
    }

    public static void main (String[] args){
        p18paraFunction obj = new p18paraFunction();
        obj.addition(10,20);
    }
}