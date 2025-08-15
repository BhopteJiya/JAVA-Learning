package com.company;
import java.util.Scanner;
public class input_output{
    public static void main(String[] args) {
 /*   byte age=34;
    int age2 =45;
    char ch= 'j';
    float f=55.30f;
    double d=33.223;

    System.out.println("age2");*/
        Scanner sc =new Scanner(System.in);
        System.out.println("enter num1");
        int a= sc.nextInt();
        System.out.println("enter num2");
        int b= sc.nextInt();
         int sum =a+b;
        System.out.println("sum of 2 no. is ");
        System.out.println(sum);


    }
}
