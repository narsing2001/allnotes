public class Test4 {
    static int a;
    static void m1(int a){
        //Test4.a=a;
        a=a;
        System.out.println(a);
    }
    public static void main(String[] args) {
        System.out.println(a);
        m1(50);
        System.out.println(a);
    }
}
/*output:
0
50
0
 */