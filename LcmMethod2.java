package com.Basicloops;
//SMALLET NUMBER DIVISIBLE ENTERED BY USER
import java.util.Scanner;

public class LcmMethod2 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Ist number:");
        int n1 = sc.nextInt();
        int tempn1=n1;
        System.out.println("Enter 2nd number:");
        int n2 = sc.nextInt();
        int tempn2=n2;
        int gcd;
        while (n1!=n2){
            if(n1>n2){
                n1=n1-n2;
            }
            if(n2>n1){
                n2=n2-n1;
            }
        }
        gcd=n1;
        int lcm=(tempn1*tempn2)/gcd;
        System.out.println(lcm);

    }
}
