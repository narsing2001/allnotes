public class prog19 {
    public static void main(String[] args) {
        int rows = 5; // change this for bigger/smaller pyramid

        for (int i = 1; i <= rows; i++) {
            // print spaces for alignment
            for (int s = 1; s <= rows - i; s++) {
                System.out.print("   "); // 3 spaces for proper gap
                //5-1*3 space=4*3=12 spaces for inner-first iteration
                //5-2*3space=3*3=9 spaces for inner-second loop
                //5-3*3spaces=2*3=6 spaces for inner-third loop
                //5-4*3spaces=1*3=3 spaces for inner-fourth loop
            }

            // print ascending numbers
            for (int j = 1; j <= i; j++) {
                System.out.printf("%3d", j);
                //print the number in three digit format if one digit
                //than remaining fill with white space from left
                //%3d-two-space+one digit from left=__a digit
                //%3d-one-space+two digit from left=_ab digit
                //%3d-zero-space+three digit from left=abc digit
            }

            // print descending numbers
            for (int j = i - 1; j >= 1; j--) {
                System.out.printf("%3d",j);
            }

            System.out.println();
        }

        /*

        int rows = 5;

for (int i = 1; i <= rows; i++) {

    int num = 1; // start each row from 1

    for (int pos = 1; pos <= rows + i - 1; pos++) {

        if (pos <= rows - i) {
            // spaces before the first number
            System.out.print("   ");
        } else {
            // print numbers
            System.out.printf("%3d", num);

            // if still before middle column → increment
            if (pos < rows) {
                num++;
            }
            // after middle column → decrement
            else {
                num--;
            }
        }
    }

    System.out.println(); // move to next row
}


         */
    }
    }


    /*
              1
           1  2
        1  2  3
     1  2  3  4
  1  2  3  4  5

  +

           1
        2  1
     3  2  1
  4  3  2  1

=
              1
           1  2  1
        1  2  3  2  1
     1  2  3  4  3  2  1
  1  2  3  4  5  4  3  2  1


     */