package com.Basicloops;

public class Factorial {
    void main(){
        int n=10;
        int fact=1;
        int fac=1;
        for (int i=n;i>0;i--){
            fact*=i;
        }
        System.out.println(fact);
        for(int i=2;i<=n;i++) {
            fac *= i;
        }
        System.out.println(fact);
    }
}
