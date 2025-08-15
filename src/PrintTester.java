import java.util.Scanner;
public class PrintTester {
    public static void main(String[] args) {
        String a; int b; double c;
        PrintTest p1= new PrintTest();
        p1.setA("jiyaa");
        p1.setB(10);
        p1.setC(12.21);

        System.out.println("a= "+p1.getA());
        System.out.println("b= "+p1.getB());
        System.out.println("c= "+p1.getC());
        System.out.println("object value= "+p1);



     /*   PrintTest p2= new PrintTest();
        Scanner s=new Scanner(System.in);
        System.out.println("enter a");
        p2.setA(s.nextLine());
        System.out.println("enter b");
        p2.setB(s.nextInt());
        System.out.println("enter c");
        p2.setC(s.nextDouble());

        System.out.println("a= "+p2.getA());
        System.out.println("b= "+p2.getB());
        System.out.println("c= "+p2.getC()); */

    }
}
