package PatternPrinting;

public class Diamond_Shape {
    public static void main(String[] args) {
        pat28(5);
    }
    static void pat28(int n){
     for (int i = 1; i <=2*n-1; i++) {
          int col=0;
        if(i<=n){
            col=i;
        }else {
            col=n-(i-n); //or 2n-1
        }
         int space=n-col;
         for (int s = 0; s < space; s++) {
             System.out.print(" ");
         }

         for (int j = 1; j <= col; j++) {
            System.out.print("* ");
        }
        System.out.println();
      }
    }
}
