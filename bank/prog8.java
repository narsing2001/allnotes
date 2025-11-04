
//programme using do-while loop
public class prog8 {
    public static void main(String[] args) {
        int i=0;
        do{
            System.out.println("iteration-"+" "+i +"th");
            i++;//without increment operator it will give us infinite loop
        }while(i<=10);
    }
}
