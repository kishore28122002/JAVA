public class p10elseIf{
    public static void main(String[] args){
        int mark =75;

        if(mark>45 && mark<65){
            System.out.println("Grade C");
        }
        else if(mark>=65 && mark<75){
            System.out.println("Grade B");
        }

        else if(mark>=75 && mark<90){
            System.out.println("Grade A");
        }
        else if(mark>=90){
            System.out.println("Grade O");
        }


    }
}