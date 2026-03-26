package com.Basicloops;
import java.util.Scanner;

class ReverseOfInt {
    public void config(){
        int logic=1;
        for (int i=1;i<4;i++){
            logic=logic*10;

            System.out.println(logic);
        }
    }
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");

        int n = sc.nextInt();
        int rev = 0;

        while(n != 0) {
            int digit = n % 10;     // get last digit
            rev = rev * 10 + digit; // build reversed number
            n = n / 10;             // remove last digit
        }
        ReverseOfInt a=new ReverseOfInt();
        //a.config();
        System.out.println("Reversed number: " + rev);
    }
}