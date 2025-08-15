import java.util.Scanner;

public class Exception2  {
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    double a,b,c;
    System.out.println("enter any 2 no.");
    a= sc.nextDouble();
    b=sc.nextDouble();
    try{
        c=a/b;
        System.out.println("ans "+c);
        int x[]={84};
         x[4]=9;

    }
    catch(ArithmeticException ae){
        System.out.println("an exception "+ae+"occurs in code because value of denominator is 0,so please enter any other value");

    }
    catch(ArrayIndexOutOfBoundsException aioe){
        aioe.printStackTrace();
    }
}
}

