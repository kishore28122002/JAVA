
interface print{
    public void printable();
}

interface scan{
    public void scanable();
}

class printer implements print,scan{
    void display(){
        System.out.println("Printer Child Class");
    }

    public void printable(){
        System.out.println("printable Paren-1 Class");
    }

    public void scanable(){
        System.out.println("Scanable Parent-2 Class");
    }

}

public class p24multipleInheritence{
 
    public static void main(String[] args){

        printer obj =new printer();
        obj.display();
        obj.printable();
        obj.scanable();
    }
}