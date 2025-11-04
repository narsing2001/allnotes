public class Test2 {
    static{
        System.out.println("static block");
    }
    public static void main(String[] args) {
        {
            System.out.println("hello from main-instance block");
        }
    }
}
/*output
----------
static block
hello from main-instance block
 */