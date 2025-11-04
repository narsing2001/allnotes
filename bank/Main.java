
//Programme for the importance of the static instance variable are-------------------------------------------------::
//staticVar  which is static is updated for both objects.
//instanceVar updated only for obj1.
//localVar gone after method finished.
class MyClass {
    // Static variable (shared by all objects)
      static int staticVar = 10;

     // Instance variable (separate for each object)
    int instanceVar = 100;
    // Instance method
    void instanceMethod() {
       // staticVar=10000;
        System.out.println("Inside instanceMethod(), instanceVar = " + instanceVar + ", staticVar = " + staticVar);
    }

}

public class Main {
    public static void main(String[] args) {
        // First object
        System.out.println("\nobj1 after obj1 changes:");
        MyClass obj1 = new MyClass();
        obj1.staticVar=200000;
        obj1.instanceMethod();
       obj1.staticVar=11111;
        obj1.instanceMethod();

        System.out.println("\nobj2 after obj1 changes:");
        MyClass obj2 = new MyClass();
      //  obj2.staticVar=5000000;
        obj2.instanceMethod();
    }
}
