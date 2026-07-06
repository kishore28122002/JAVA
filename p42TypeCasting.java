public class p42TypeCasting{
    public static void main(String[] args){

        //Type Casting only used in premitive datatype 

        // 1) Widening Casting

        // byte--->short--->int--->long--->float--->double

        //converting a small datatype  into a large datatype

        int a =10;

        double b =a;

        System.out.println(b);


        // 2) Narrowing Casting

        //double--->float--->long--->int--->short--->byte

        //converting a large datatype  into a small datatype

        double ab =10.0;

        int ba =(int)ab;

        System.out.println(ba);


    }
}