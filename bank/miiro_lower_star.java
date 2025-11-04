/*programme to  print the triangular mirror pattern
    * * * * * * *
     * * * * * *
      * * * * *
       * * * *
        * * *
         * *
          *
          *
         * *
        * * *
       * * * *
      * * * * *
     * * * * * *
    * * * * * * *


 */

public class miiro_lower_star {
    public static void main(String[] args) {
        int n = 7;
        int i, j;
        //outer loop-1 for upper half-----------------------------------------------------------------------------
        for (i = 1; i <= n; i++) {
            for (j = 1; j < i; j++) {
                //inner loop-1 for whitespace
                System.out.print(" ");
            }
            for (j = i; j <= n; j++) {
                //print star
                System.out.print("*" + " ");
            }
            System.out.println();
          }

        //lower loop-2 for the lower half---------------------------------------------------------------------
        for(i=n-1;i>=0;i--){
            //lower white spaces
            for(j=0;j<i;j++){
                System.out.print(" ");
            }
            //lower star pattern
            for(j=i;j<=n-1;j++){
                System.out.print("*"+" ");
            }
            System.out.println();

        }
        }
    }