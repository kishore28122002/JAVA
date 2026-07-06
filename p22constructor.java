
public class p22constructor{

    String name;
    int storage;
    String color;
    double prize;

    //Default Constructor

    p22constructor(){
        System.out.println("Object is created for Teacher1-Default Constructor");
    }

    // Parameter Constructor

    p22constructor(String name, int storage, String color, double prize){
        this.name = name;
        this.storage = storage;
        this.color = color;
        this.prize = prize;
    }

    void display(){
        System.out.println("Name: "+name);
        System.out.println("Storage: "+storage);
        System.out.println("Color: "+color);    
        System.out.println("Prize: "+prize);
    }

    public static void main(String[] args){

        p22constructor Teacher = new p22constructor("Lenova",64,"Black",55000.00);
        p22constructor Teacher1 = new p22constructor();

        Teacher.display();

    }
}