//Write Program using If statements.
import java.util.Scanner;

public class prog1 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int a=100;
        System.out.println("enter the number:");
        int n=sc.nextInt();
        if (n>=100){
            System.out.println("number is greater than or equal to 100");
        }
    }

}
/*output:
enter the number:100
number is greater than or equal to 100
*/