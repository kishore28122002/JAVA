public class p11nestedIf{
    public static void main(String[] args){

        String Uname ="kishore";
        int password =123;
        boolean login =false;

        if(Uname=="kishore" && password==123){
            if(login){
                System.out.println("Log In Success");
            }
            else{
                System.out.println("LogIn Faild");
            }
        }
        else{
            System.out.println("UserName Or PassWord Not match");
        }

    }
}