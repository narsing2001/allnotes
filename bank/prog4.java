//programme to print that number is even or the odd
import java.util.Scanner;

public class prog4 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number:");
        int num=sc.nextInt();
        if(num%2==0){
            System.out.println("even no");
        }else{
            System.out.println("odd no");
        }
    }

}
