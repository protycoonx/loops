package com.Basicloops;

public class SumOfDigits {
    void main(){
        int sum=0;
        int n=9911;
        int product=1;
//        while(n!=0) {
//            sum = sum + n % 10;
//            n = n / 10;
//        }
 //       System.out.println(sum);
        while(n!=0){
            int x=n%10;
           product = x*product;
           n = n / 10;
        }
        System.out.println(product);
    }

}
