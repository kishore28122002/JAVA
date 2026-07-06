class A{
    void Amethod(){
        System.out.println("Method A");
    }
}

interface B{
    public void Bmethod();
}

interface C{
    public void Cmethod();
}

class D extends A implements B,C{
    void Dmethod(){
        System.out.println("Method D");
    }
    public void Bmethod(){
        System.out.println("Method B");
    }
    public void Cmethod(){
        System.out.println("Method C");
    }
}

public class p27hybridInheritence{
    public static void main(String[] args){
        D obj = new D();
        obj.Amethod();
        obj.Bmethod();
        obj.Cmethod();
        obj.Dmethod();
    }
}