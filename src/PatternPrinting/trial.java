package PatternPrinting;

public class trial {
    public static void main(String[] args) {
        love(4);
    }
    static void love(int n){
        //first part
        for (int i = 2; i <=n ; i++) {
            int space=n-i;
            for (int s=0;s<space;s++){
                System.out.print(" ");
            }
            for (int j = 1; j <=i ; j++) {
                System.out.print("* ");
            }
            for (int s=0;s<2*space;s++){
                System.out.print(" ");
            }
            for (int j = 1; j <=i ; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        //second part
        for (int i = 2*n; i >=1 ; i--) {
            int space=2*n-i;
            for (int s=0;s<space;s++){
                System.out.print(" ");
            }
            for (int j = 1; j <=i ; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
