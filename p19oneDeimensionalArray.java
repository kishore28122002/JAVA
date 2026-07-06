public class p19oneDeimensionalArray{

    public static void main(String[] args){

        String[] colors ={"Red","Blue","Green","Yellow"};

        System.out.println("Before Change The Array");

        for(int i=0;i<colors.length;i++){
            System.out.println("Color"+(i)+":"+colors[i]);
        }

        System.out.println("After Change The Array");

        colors[2]="Orange";

        colors[3]="Pink";

        for(int i=0;i<colors.length;i++){
            System.out.println("Color"+(i)+":"+colors[i]);
        }

    }
}