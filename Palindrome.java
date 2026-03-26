package com.Basicloops;

public class Palindrome {
    void main(){
        int n=1001;
        int a=n;
        int rev=0;
        while(n!=0){
            int digit=n%10;
            rev=rev*10+digit;
            n=n/10;
        }
        if (rev==a){
            System.out.println("palindrome");
        }
        else System.out.println("not a palindrome");
    }
}
