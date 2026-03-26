package com.Basicloops;

public class Composit {
    static void main() {
        int num=81;
        int  x=0;
        for(int i=2;i<=Math.sqrt(num);i++){
            if(num%i==0){// i is a factor
                x=1;
                break;
            }

        }
        if(x==1) System.out.println("composit");
        else System.out.println("prime");
    }
}
