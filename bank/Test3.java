public class Test3 {
    static{
        System.out.println("static block-1");
    }
    public static void main(String[] args) {
        System.out.println("hello from main");
    }
    static{
        System.out.println("static block-2");
    }
}
/*output:
------------
static block-1
static block-2
hello from main
 */