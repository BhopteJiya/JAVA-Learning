import java.util.Scanner;

public class Exception {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        double a,b,c;
        System.out.println("enter any 2 no.");
        a= sc.nextDouble();
        b=sc.nextDouble();
        try{
            c=a/b;
            System.out.println("ans "+c);
        }
        catch(ArithmeticException ae){
            System.out.println("an exception "+ae+"occurs in" +
                    " code because value of denominator is 0" +
                    ",so please enter any other value");
            b=sc.nextDouble();
            c=a/b;
            System.out.println("ans"+c);
        }
    }
}
