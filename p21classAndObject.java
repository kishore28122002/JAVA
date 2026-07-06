public class p21classAndObject{

    String Name;

    String Position;

    double Salary;

    void display(){
        System.out.println("Employee Name :" + Name);
        System.out.println("Employee Position :" +Position);
        System.out.println("Employee Salary :" + Salary);
        System.out.println("--------------------------------------");
    }

    public static void main(String[] args){

    p21classAndObject ob1 =new p21classAndObject();
    p21classAndObject ob2 =new p21classAndObject();

    ob1.Name ="Kishore";
    ob1.Position ="SoftWere Developer";
    ob1.Salary =25000.00;

    ob2.Name ="RamanKishore";
    ob2.Position ="SoftWere Developer";
    ob2.Salary =55000.00;

    ob1.display();
    ob2.display();

    }

}