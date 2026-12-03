package PatternPrinting;

import java.util.Scanner;

public class Pattern {
    public static void main(String[] args) {
        System.out.print("enter the number of rows:");
        Scanner in=new Scanner(System.in);
        int x= in.nextInt();
        pat5(x);
    }
    //square
    static void pat1(int n) {

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    static void pat2(int n) {

        for (int i = 0; i < n; i++) {
            for (int j = 0; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    static void pat3(int n) {

        for (int i = n; i > 0; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    static void pat4(int n) {

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j);
            }
            System.out.println();
        }
    }

    static void pat5(int n) {

        for (int i = 1; i <=2*n-1; i++) {
            int col=0;
            if(i<=n){
                col=i;
            }else {
                col=n-(i-n); //or 2n-1
            }
            for (int j = 1; j <= col; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

}
