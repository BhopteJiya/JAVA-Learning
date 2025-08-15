import java.util.Scanner;
public class Palindrome {
    public static void main(String[] args) {
        int n, p,sum=0,temp;
        Scanner s=new Scanner(System.in);
        System.out.println("enter n ");
        n=s.nextInt();
          temp=n;
        while(n>0){
            p=n%10;
            sum=(sum*10)+p;
            n=n/10;
        }
        if(temp==sum){
            System.out.println("palindrome hai ");
        }else
            System.out.println("palindrome nhi hai");

    }
}
