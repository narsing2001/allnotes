/*
20) Write a program to print
   *
   *     *
   *     *     *
   *     *     *       *
   *     *     *       *      *
 */


public class prog18 {
    public static void main(String[] args) {
        int n=5;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print("*"+" ");
            }
            System.out.println();
        }
    }
}
