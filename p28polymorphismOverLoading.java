public class p28polymorphismOverLoading{
    void add(int a, int b){
        System.out.println("Sum of a and b is: "+(a+b));
    }

    void add(double a, double b){
        System.out.println("Sum of and b is: "+(a+b));
    }

    void add(String name){
        System.out.println("My name is: "+name);
    }


    public static void main(String[] args){
        p28polymorphismOverLoading obj = new p28polymorphismOverLoading();
        obj.add("Admin");
        obj.add(5.5,6.5);
        obj.add(6,5);
    }
}