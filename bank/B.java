//call A class main method from the B class main method

class A{
public static void main(String[]args){

System.out.println("main class-A");
}
}

class B{
public static void main(String args[]){
System.out.println("Main method in class-B");
String[] a={};
A.main(a);

}
}

/*output:
C:\Users\Narsing Patil\OneDrive\Desktop\tdit_practise>java B
Main method in class-B
main class-A
*/