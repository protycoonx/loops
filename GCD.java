package com.Basicloops;
import java.util.Scanner;
import java.util.*;
public class GCD {
    static void main(){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter First Number :");
        int num1=sc.nextInt();
        System.out.println("Enter First Number :");
        int num2=sc.nextInt();
        int gcd=1;
        for(int i=1;i<=num1 && i<=num2;i++){// using for loop
            if(num1%i==0 && num2%i==0){
                gcd=i;
            }
        }
        System.out.println(gcd);

    }
}
