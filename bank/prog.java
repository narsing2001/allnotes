import java.util.Scanner;

public class prog {
    public static void main(String[] args) {
        System.out.println("enter number:");
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        if(num>=1){
            System.out.println("no is positive");
        }else{
            System.out.println("no is negative");
        }
        //sc.close();
    }
}

