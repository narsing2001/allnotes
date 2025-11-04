import java.util.Scanner;
//print the large number among the two number using (scanner)
public class prog3 {
    public static void main (String[] args){
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter the first number:");
        int num1=sc.nextInt();
        System.out.print("enter the second number:");
        int num2=sc.nextInt();
        if(num1>num2){
            System.out.println("number"+" "+num1+" "+"is large number");
        }
        else{
            System.out.println("number"+" "+num2+" "+"is large number");
        }
    }
}
