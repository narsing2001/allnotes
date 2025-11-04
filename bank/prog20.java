/* write a programme to print

            1
         1  2  1
      1  2  3  2  1
   1  2  3  4  3  2  1
1  2  3  4  5  4  3  2  1
*/
public class prog20 {
    public static void main(String[] args) {
        int rows = 5;

        for (int i = 1; i <= rows; i++) {
            // spaces before first number
            for (int s = 1; s <= rows - i; s++) {
                System.out.print("   "); // 3 spaces
            }
            // ascending numbers
            for (int j = 1; j <= i; j++) {
                System.out.print(j+"  ");//2 spaces
            }
            // descending numbers (avoid repeating middle)
            for (int j = i-1; j >= 1; j--) {
                System.out.print(j+"  "); //2 spaces
            }
            System.out.println();
        }

    }
}

