public class p17returnFunction{

    static int addition(int a , int b){
       int c= a+b;
        return c;
    }

    double sub(double a,int b){
        double c=a-b;
        return c;
    }

    String name(String user){
        return user;
    }

    boolean pass(boolean p){
        return p;
    }

    char grade(char g){
        return g;
    }




public static void main(String[] args){

    p17returnFunction obj = new p17returnFunction();

    System.out.println("(Integer) addition of two numbaers A+B = "+ addition(10,20));

    System.out.println("(double) subtraction of two numbaers A-B = "+ obj.sub(10.5,5));

    System.out.println("(String) User Name = "+ obj.name("Kishore"));

    System.out.println("(boolean) Pass Or fail = "+ obj.pass(true));

    System.out.println("(Char) Grade = "+ obj.grade('O'));

}

}
