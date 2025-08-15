import java.util.Scanner;

public class SumOfArray {
    public static void main(String[] args) {
         int n=5; double sum=0;

        Scanner s =new Scanner(System.in);
        System.out.println("enter elements in array");

        double Array[] = new double[5];
        for(int i=0;i<n;i++){
        Array[i]=s.nextDouble();
        }
        for(int i=0;i<n;i++){
            System.out.println(Array[i]);
        sum = sum +Array[i];
        }
        System.out.println("sum is"+sum);
    }
}
