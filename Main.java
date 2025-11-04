class Animal {
    void sound() {
        System.out.println("Animal makes a sound");
    }
}

class Dog extends Animal {
    void bark() {
        System.out.println("Dog barks");
    }
}

public class Main {
    public static void main(String[] args) {
        Animal a = new Dog(); // upcasting
        Dog d = (Dog)a;
        d.bark();
        d.sound();


//        if (a instanceof Dog) {
//            Dog d = (Dog) a; // downcasting
//            d.bark();        // Dog-specific method
//        } else {
//            System.out.println("Not a Dog");
//        }


    }
}
