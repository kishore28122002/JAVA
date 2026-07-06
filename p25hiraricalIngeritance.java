class parent{
    void display(){
        System.out.println("This is parent class method");
    }
}

class child1 extends parent{
    void child1(){
        System.out.println("This is Child1 class method");
    }
}

class child2 extends parent{
    void child2(){
        System.out.println("This is Child2 class method");
    }
}

public class p25hiraricalIngeritance{
    public static void main(String[] args){
        child1 c1 = new child1();
        child2 c2 = new child2();

        c1.child1();
        c1.display();

        System.out.println("======================");
        
        c2.child2();
        c2.display();
    }
}