public class Test5 {
    static int a;
    static void m1(int a){
       // Test5.a=a;
        a=Test5.a;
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
0
0
 */