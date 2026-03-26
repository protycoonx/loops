package com.Basicloops;//LCM MEANS SMALLEST NUMBER DIVISIBLE ENTERED BY USER
import java.util.Scanner;
public class LcmMethod1 {
    static void main(){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Ist number:");
        int n1=sc.nextInt();
        System.out.println("Enter 2nd number:");
        int n2=sc.nextInt();
        int lcm=(n1>n2)?n1:n2;
        while(true){
            if(lcm%n1==0 && lcm%n2==0){
                System.out.println(lcm);
                break;
            }
            ++lcm;
        }
    }
}
