package PatternPrinting;

import java.util.Scanner;

public class pat {
    public static void main(String[] args) {
        System.out.print("enter the limit of pattern :");
        Scanner in=new Scanner(System.in);
        int n= in.nextInt();
       pattern17(n);
       pattern18(n);
    }
    static void pattern17(int n){
        for (int i = 1; i <=2*n-1 ; i++) {
            int col=0;
            if (i<=n) {
                 col=i;
            }else {
                col=n-(i-n);
            }
            int space=n-col;
            for (int s = 0; s < space; s++) {
                System.out.print(" ");
            }
            for (int j = col; j >=1 ; j--) {
                System.out.print(j);
            }
            for (int j = 2; j <=col ; j++) {
                System.out.print(j);
            }
            System.out.println();
        }
    }
    static void pattern18(int n){
        for (int i = 1; i <=2*n ; i++) {
            int col=0;
            if (i<=n){
             col=n-i+1;
            }else {
                col=i-n;
            }
            for (int j = 1; j <=col ; j++) {
                System.out.print("*");
            }
            int space=2*(n-col);
            for (int s=0;s<space;s++){
                System.out.print(" ");
            }
            for (int j = 1; j <=col ; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

    }
}
