import java.util.Scanner;

public class BoxTester {
    public static void main(String[] args) {

        Box b1=new Box();
        System.out.println(b1);
        Box b2=new Box(5,10);
        System.out.println(b2);
        Box b3=new Box(b1);
        System.out.println(b3);
        Box b4=new Box(6,7,8);
        System.out.println(b4);
        Box b5=new Box(25);
        System.out.println(b5);
        Box b6=new Box();
        System.out.println(b6);
        //volume
        int l,b,h;
      /*  Scanner sc = new Scanner(System.in);
        System.out.println("enter l,b,h");
        l = sc.nextInt();
        b = sc.nextInt();
        h = sc.nextInt();
        System.out.println("area is");
        area = l*b*h;
        System.out.println(area); */

        System.out.println("vol is "+b1.volume());
        System.out.println("vol2 is "+b2.volume());
        System.out.println("vol3 is "+b3.volume());

    }

    }

