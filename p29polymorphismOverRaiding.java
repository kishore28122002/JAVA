class Employee{
    void calculate_salary(){
        System.out.println("Salary Calculation");
    }
}

class Hr extends Employee{
     @Override
    void calculate_salary(){
        double Salary = 45000.0;
        System.out.println("Salary: "+Salary);
    }
    
}

class intern extends Employee{
    @Override
    void calculate_salary(){
        int hours = 40;
        double Salary = 200;
        double total = hours*Salary;

        System.out.println("Intern Salary: "+total);
    }
}

public class p29polymorphismOverRaiding{
    public static void main(String[] args){
        Employee emp;   //Upcasting

        emp = new Employee();
        emp.calculate_salary();

        emp = new Hr();
        emp.calculate_salary();

        emp = new intern();
        emp.calculate_salary();
        
    }
}
