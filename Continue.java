package com.Basicloops;

public class Continue {
    public static void main(String[] args){
        for(int i=0;i<20;i++){
            System.out.print(i);
            if(i==7) {
                System.out.println("");
                continue;
            }
            System.out.println("good moring");
        }
    }
}
