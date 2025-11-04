/*square_diagonal pattern bothe left and right square diagonal

 ************
 **        **
 * *      * *
 *  *    *  *
 *   *  *   *
 *    **    *
 *    **    *
 *   *  *   *
 *  *    *  *
 * *      * *
 **        **
 ************

 */

public class square_diagonal {
    public static void main(String[] args) {
        int i,j;
        int row=12;
        //int col=8;
        for(i=1;i<=row;i++){
            for(j=1;j<=row;j++){
                if(i==1||i==row||j==1||j==row||i==j||j==row-i+1) {
                    System.out.print("*");
                }else {
                    System.out.print(" ");
                }

            }
            System.out.println();
        }
    }

}
