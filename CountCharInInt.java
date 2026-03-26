package com.Basicloops;
import java.util.Scanner;
public class CountCharInInt {
    public void config(int n){
            int count = 0;
            while(n != 0){
                n = n / 10;
                count++;
            }
        System.out.println(count);

    }
    void main(){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        CountCharInInt refVar=new CountCharInInt();
        refVar.config(n);
    }
}
