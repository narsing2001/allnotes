import  java.util.Scanner;
//write a programme to find the largest of the three no take input from the user(use Scanner) class
public class prog7 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter the first number:");
        int num1=sc.nextInt();
        System.out.print("enter the second number:");
        int num2=sc.nextInt();
        System.out.print("enter the third number:");
        int num3=sc.nextInt();
        if(num1>num2 && num1>num3){
            System.out.println("largest no is:"+num1);
        }
        if(num2>num1 && num2>num3){
            System.out.println("largest no is:"+num2);
        }
        if(num3>num2 && num3>num1){
            System.out.println("largest no is:"+num3);
        }

    }
}
