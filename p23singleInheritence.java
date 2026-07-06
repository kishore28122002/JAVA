class vehicle{

    void display(){
        System.out.println("Parent Class");
    }
}

class twoWheller extends vehicle{
    void display1(){
        System.out.println("Child Class");
    }
}

public class p23singleInheritence{

    public static void main(String[] args){

        twoWheller obj =new twoWheller();

        obj.display1();
        obj.display();

    }

}