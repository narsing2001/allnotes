import java.util.Scanner;
//programme using the if else
public class prog2 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int a=100;
        System.out.println("enter the number:");
        int n=sc.nextInt();
        if (n>=100){
            System.out.println("number is greater than or equal to 100");
        }else{
            System.out.println("number is less than the 100");
        }
    }
}
