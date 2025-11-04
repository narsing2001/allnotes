//same method name in the different classes

class A{
void show(){
System.out.println("hello i am show in the class-A");
}
}
class B{

void show(){
System.out.println("hello i am show in the class-B");

}
}

public class ex3{

public static void main(String args[]){

A a=new A();
a.show();

B b=new B();
b.show();

}

}
/*output:
C:\Users\Narsing Patil\OneDrive\Desktop\tdit_practise>javac ex3.java

C:\Users\Narsing Patil\OneDrive\Desktop\tdit_practise>java ex3
hello i am show in the class-A
hello i am show in the class-B

*/