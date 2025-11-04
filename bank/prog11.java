//Write program to print the even numbers between two numbers order may be increment or decrement?

import java.util.Scanner;
public class prog11 {
    public static void main(String[] args) {
        int min,max;
        Scanner sc=new Scanner(System.in);
        System.out.print("enter the first no:");
        int num1=sc.nextInt();
        System.out.print("enter the second no:");
        int num2=sc.nextInt();
        //find the min and max
        if(num1>num2){
             max=num1;
             min=num2;
        }else{
             max=num2;
             min=num1;
        }
//iterate the loop start from the min and till the max use if condition for the even no
        for(int i=min;i<=max;i++){
            if(i%2!=0){
                continue;
            }
            System.out.println("even no is:"+i);
        }

    }
}
/*output:------------------------------------------------------------------------------------------------------
enter the first no:10
enter the second no:20
even no is:10
even no is:12
even no is:14
even no is:16
even no is:18
even no is:20
 */