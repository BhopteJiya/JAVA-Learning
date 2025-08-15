
import java.util.Scanner;
public class PrimeNo {
    public static void main(String[] args) {
        int i,n; int flag=0;
        Scanner s=new Scanner(System.in);
        System.out.println("enter n");
        n= s.nextInt();

        if(n==0||n==1) {
            System.out.println(" prime nahi h re");
        }
        else {
            for (i = 2; i <= n / 2; i++) {
                if (n % i == 0) {
                    System.out.println("prime nahi haii re");
                    flag = 1;
                    break;
                }
            }
            if (flag == 0)
                System.out.println(" prime h re");

        }
    }
}
