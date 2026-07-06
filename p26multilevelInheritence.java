class grandFather{
    void display(){
        System.out.println("Grand Parent Class");
    }
}

class father extends grandFather{
    void display1(){
        System.out.println("Parent Class");
    }
}

class son extends father{
    void display2(){
        System.out.println("Child Class");
    }
}

public class p26multilevelInheritence{

    public static void main(String[] args){

        son obj =new son();

        obj.display();
        obj.display1();
        obj.display2();

    }

}