package com.Basicloops;

public class Fabinocci {
    public void output(int n,int c,int p){
        for (int i=0;i<n;i++){
            int newVal=c+p;
            p=c;
            c=newVal;
            System.out.print( newVal+" ");
        }
    }
    void main(){
        int n=10;
        int c=1;
        int p=0;
        Fabinocci obj=new Fabinocci();
        System.out.print(" 0 1 ");
        obj.output(n,c,p);


    }
}
