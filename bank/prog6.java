import java.util.Scanner;
//programme to check year is leap year or not
public class prog6 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the year number");
        int n=sc.nextInt();
        if((n%4==0 && n%100!=0)||(n%400==0)){
            System.out.println(n+":year is leap year");
        }else{
            System.out.println(n+":year is not leap year");
        }
    }
}
