import java.util.Scanner;

public class AreaOfCircle {
    public static void main(String args[]){
        double r,area;
        Scanner sc = new Scanner(System.in);
        System.out.println("enter r");
        r = sc.nextInt();
        System.out.println("area is");
        area = 3.14*r*r;
        System.out.println(area);
    }
}
