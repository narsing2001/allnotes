import java.util.Scanner;

public class prog10 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter upto print no:");
        int n=sc.nextInt();
        for(int i=0;i<=n;i++){
            if(i%2==0){
                continue;
            }
            System.out.println("printing-"+i+"th"+"-iteration");
        }
    }
}
/*output:
enter upto print no:20
printing-1th-iteration
printing-3th-iteration
printing-5th-iteration
printing-7th-iteration
printing-9th-iteration
printing-11th-iteration
printing-13th-iteration
printing-15th-iteration
printing-17th-iteration
printing-19th-iteration
 */