package com.cdn_lp;

import java.util.Scanner;

public class fibonacii {
    //1,1,2,3,5,.....nth
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.print("Enter the nth number :");
        int n= in.nextInt();
           print(n);
    }
    static void print(int n){
        int a=1;
        int b=1;
        int c = 0;
        if (n<=0){
            System.out.println("Please enter any positive number!!");
        }
        if (n < 2) {
            System.out.println("There should be at least 2 element! ");
            return ;
        }
        System.out.print("The fibonacci number up to "+n+"th term is: ");
        System.out.print(a+" "+b);
        for (int i = 3;  i <= n ; i++) {
            c=a+b;
            a=b;
            b=c;
            System.out.print(" "+c);
        }

    }
}

