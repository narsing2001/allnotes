//14) Write a program to find out squares and cubes from 1- 10 numbers?
import java.util.Scanner;
public class prog12 {
    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);
        System.out.print("enter the number which is square-root/cube-root of the given no:");
        double num1=sc.nextDouble();

        // Pause for 2 seconds (2000 milliseconds)
        //System.out.println("Processing...");
        try{

            System.out.println("Processing................!");
            Thread.sleep(4000);

        }catch (InterruptedException e){
            System.out.println("Exception"+e);
        }

        // Calculate square root and cube root logic-1
        double squareRoot = Math.pow(num1, 0.5);
        double cubeRoot = Math.pow(num1, 1.0 / 3.0);

        // Calculate square root and cube root logic-2
        //double squareRoot1 = Math.sqrt(num); // use Built-in method for square root
       // double cubeRoot1 = Math.cbrt(num);   // use Built-in method for cube root

        System.out.println("square root of the " +num1+" "+"is"+" "+squareRoot);
        System.out.println("cube root of the " +num1+" "+"is"+" "+cubeRoot);

        System.out.print("enter the number:");
        double num2=sc.nextDouble();


        boolean isPerfectSquare = (num1 == num2*num2);
        if(isPerfectSquare){
            System.out.println(num1+": is perfect square root of :"+num2);
        }else{
            System.out.println(num1+"  is not perfect square root :"+num2);
        }


        boolean isPerfectCube = (num1==num2*num2*num2);
        if(isPerfectCube){
            System.out.println(num1+":is the perfect cube root no:"+num2);
        }else{
            System.out.println(num1+" is the not perfect cube root no:"+num2);
        }


        System.out.println("--------------------------------------------------------------------------------------");
        System.out.println("Method-2 programme to find the perfect squareroot and cuberoot from the 1 to 10:");

        // Check perfect square using math function-----------------------------------------------------
        int sqrt = (int) Math.round(Math.sqrt(num1));
        boolean isPerfectSquare1 = (sqrt * sqrt == num1);
        if(isPerfectSquare1){
            System.out.println(num1+":"+"perfect Square");
        }else{
            System.out.println(num1+":"+"not perfect Square");
        }

        // Check perfect cube using the math function-----------------------------------------------------
        int cbrt = (int) Math.round(Math.cbrt(num1));
        boolean isPerfectCube2 = (cbrt * cbrt * cbrt == num1);

        if(isPerfectCube2){
            System.out.println(num1+":"+"have perfect cube");
        }else{
            System.out.println(num1+":"+"not have perfect Cube");
        }
        System.out.println("---printing-the-square-and-cubes of the no from 1 to 10--------------------------------");
        for(int i=0;i<=10;i++){
            System.out.println("square root of:"+i+"="+i*i);
            System.out.println("cube root of:"+i+"="+i*i*i);
        }
    }
}
