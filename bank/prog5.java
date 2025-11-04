import java.util.Scanner;
// write a programme to check two no are equal or not
public class prog5 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter the first number:");
       float num1=sc.nextFloat();
        System.out.print("enter the second number:");
        float num2=sc.nextFloat();
        if (num1!=num2){
            System.out.println("two no are not equal");
        }else{
            System.out.println("two no are  equal");
        }

    }
}

/*
enter the first number:39
enter the second number:20
two no are not equal
 ---------------------
enter the first number:10
enter the second number:10
two no are  equal

 */
