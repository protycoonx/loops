package com.Basicloops;//GREATEST NUMBER DIVISIBLE BY BOTH NUMBER
import java.util.Scanner;
import java.util.*;
public class GCDWhile {
    static void main(){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter First Number :");
        int num1=sc.nextInt();
        System.out.println("Enter First Number :");
        int num2=sc.nextInt();
        int gcd=1;
       while(num1!=num2){
           if(num1>num2){
               num1=num1-num2;
           }
           if(num2>num1){
               num2=num2-num1;
           }
       }
        System.out.println(num1);

    }
}
