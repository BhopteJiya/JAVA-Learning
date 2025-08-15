import java.util.Scanner;

public class SimpleIntrest {
    public static void main(String[] args) {
        double p,r,t,si;
        Scanner sc = new Scanner(System.in);
        System.out.println("enter p");
        p= sc.nextDouble();
        System.out.println("enter r");
        r= sc.nextDouble();
        System.out.println("enter t");
        t= sc.nextDouble();
        System.out.println("simple intrest is");
        si = p*r*t/100;
        System.out.println(si);

    }
}
