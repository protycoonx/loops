package com.Basicloops;
import java.util.Scanner;

public class AramStrong {

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int a = n, x = n;
        int count = 0;
        int logic = 0;

        while(n != 0){
            n = n / 10;
            count++;
        }

        while(a != 0){
            int b = a % 10;
            logic += (int)Math.pow(b, count);
            a = a / 10;
        }

        if(logic == x)
            System.out.println("is armstrong");
        else
            System.out.println("not Armstrong");

        sc.close();
    }
}