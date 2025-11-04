/*write a programme to print the pascal triangle
      1
     1 1
    1 2 1
   1 3 3 1
  1 4 6 4 1
 1 5 10 10 5 1

 */

public class pascal_patt {
    public static void main(String[] args) {
        int row=5;
        //for white space
        for(int i=0;i<=row;i++){
            for(int j=0;j<=row-i;j++){
                System.out.print(" ");
            }

            //for printing the pascal number in triangular format
            int num=1;
            for(int j=0;j<=i;j++){
                System.out.print(num+" ");
                num = num * (i - j) / (j + 1);

            }
            System.out.println();
        }
    }
}
