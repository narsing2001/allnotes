//Write program using ‘this’ keyword where we can use and where we cannot
 class A{
    //when instance variable and local variable has same identifiers
    //than use this keyword
    int a;
    int b;

    String str1;
    String str2;
    A(int a,int b){
        this.a=a;
        this.b=b;
        System.out.println("a:"+a+" "+"b:"+b);
    }
    //must use this to diffrentiate current instance and class instance
    void m1(String str1,String str2){
        this.str1=str1;
        this.str2=str2;
        System.out.println("str1:"+str1+" "+"str2:"+str2);
    }
// here no need to use this
    int c;
    int d;
    void m2(int x,int y){
        c=x;
        d=y;
        System.out.println("c:"+c+" "+"d:"+d);
    }

}
public class Test8 {
    public static void main(String[] args) {
         A t1=new A(10,20);
         t1.m1("Narsing","Patil");
         t1.m2(30,40);
    }
}
/*output
a:10 b:20
str1:Narsing str2:Patil
c:30 d:40

 */