package com.Basicloops;

public class PrintingFactsOfANum {
    static void main() {
        
        int n=100;
        int l=0;
        int x=120;
        for (int i=1;i<=n/2;i++){
            if(n%i==0){
                l=i;
                System.out.print(l+" ");
            }
        }
        System.out.println();
        for (int i=1;i<=x/2;i++){
            if(x%i==0) {
                l = i;
                System.out.print(l+" ");
            }
        }
    }
}
