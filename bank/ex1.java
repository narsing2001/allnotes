//create programme without the main method support only upto jdk7

public class ex1{
static{
System.out.println("hi my name is narsing");
System.exit(0);

}

}

/*output:
Error: Main method not found in class ex1, please define the main method as:
   public static void main(String[] args)
or a JavaFX application class must extend javafx.application.Application

*/