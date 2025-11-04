//one user defined method call the another user defined method

class example2{

void fun1(){

System.out.println("Hi i am fun1 method");
  fun2();

}

void fun2(){
System.out.println("hi i am fun2 method");

}

}

public class ex2{

public static void main(String args[]){

example2 e=new example2();
e.fun1();

}

}

/*output:

C:\Users\Narsing Patil\OneDrive\Desktop\tdit_practise>javac ex2.java

C:\Users\Narsing Patil\OneDrive\Desktop\tdit_practise>java ex2
Hi i am fun1 method
hi i am fun2 method

*/