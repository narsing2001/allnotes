package narsing.patil;

class A{

}
class B extends A{

}
class C extends B{

}

//passing the arguments to m1() method of A,B,C reference type method type with overloaded method m1()
class Overload{
    void m1(A a){
        System.out.println("m1-A method");
    }
    void m1(B b){
        System.out.println("m1-B method");
    }
    void m1(C c){
        System.out.println("m1-C method");
    }
}

//Override1 method-----------------------------------------------------------
class Overload1 {
    void m2(A a)
    {
        System.out.println(" I am in m1-A");
    }
    void m2(B b) {
        System.out.println("I am in m1-B");
    }
    void m2(C c) {
        System.out.println("I am in m1-C");
    }

}
//Overload2--------------------------------------------------------------
class Overload2{
    void m3(A a) {
        System.out.println(" I am in m1-A");
    }
    void m3(String s) {
        System.out.println("I am in m1-B");
    }
    void m3(Object o) {
        System.out.println("I am in m1-C");
    }
}

//Overload3---------------------------------------------------------------------------------------------
class Overload3 {
    void msg(Object obj) {
        System.out.println("Good");
    }

    void msg(String str) {
        System.out.println("Better");
    }

    void msg(Integer itr) {
        System.out.println("Best");
    }
}
//overload4--------------------------------------------------------------------------
class Overload4{
    void msg1(Object obj) {
        System.out.println("Good");
    }
    void msg1(String str) {
        System.out.println("Better");
    }
    void msg1(Integer itr) {
        System.out.println("Best");
    }
}

//overload5------------------------------------------------------------------------
class Overload5{
    public static void m5(int a) {
        System.out.println("int");
    }
    public static void m5(short a) {
        System.out.println("short");
    }
    public static void m5(Object a) {
        System.out.println("object");
    }
    public static void m5(String a)
    {
        System.out.println("String");
    }
}

//Overloads6---------------------------------------------------------------------------------
class  Overload6{
    public static void msg2(long a, int b) {
        System.out.println("Hello");
    }
    public static void msg2(int a, long b) {
        System.out.println("Hi");
    }

}
//overload7------------------------------------------------------------------------------------
class Overload7{
    public  void test(char[] charArr) {
        System.out.println("char array");
    }
    public void test(int[] intArr) {
        System.out.println("int array");
    }
}
//Overload8--------------------------------------------------------------------------------
class Overload8{
//    public void test(int i) {
//        System.out.println("int");
//    }
    public void test(Number n) {
        System.out.println("Number");
    }
    public void test(Integer i) {
        System.out.println("Integer");
    }
}

//Overload9------------------------------------------------------------------------
class Overload9{
//    public void test1(Integer i1) {
//        System.out.println("Integer-wrapper");
//    }

    public void test1(int c4){
        System.out.println("int ");
    }

    public void test1(int... i) {
        System.out.println("int primitive varags");
    }

//    public void test1(char... c1) {
//        System.out.println("Char varargs");
//    }

// in these scenario byte and short is more specific  when call with no args compiler will generate error

    public void test1(byte... c2){
        System.out.println("byte varargs");
    }

    public void test1(short... c3){
        System.out.println("short varargs");
    }

    public void test(long... l) {
        System.out.println("long varargs");
    }

    public void test(float... f) {
        System.out.println("float varargs");
    }

    public void test(double... d) {
        System.out.println("double varargs");
    }

}
    public class MainImp_Overloading {
    public static void main(String[] args) {
        Overload a=new Overload();
        A a1=new A();
        a.m1(a1);
        B b1=new B();
        a.m1(b1);
        C c1=new C();
        a.m1(c1);
        System.out.println("reference of B and child of C");
        B bc=new C();
        a.m1(bc);
        System.out.println("reference of A and child of B");
        A ab=new B();
        a.m1(ab);

        System.out.println("check passing the null values-----------------");
        Overload1 o1=new Overload1();

        /*here the child version is going to be executed beacause
        A is parent class B ,B is parent class of C so,C is child class of B
        call to m2() method with null argument executes the third versionof m2()(of type class C) mwthod
        with arguments c of type C because while resolving overloaded method compiler always uses the
        presidency for child type arguments when ot always has parent child relatonship
         */
        o1.m2(null);
//---------------------------------------------------------------------------------------------------------------------------------------
        Overload2 o2=new Overload2();
       // o2.m3(null);   //compile time ambiguous error
/* 02.m3(null)
-in this scenario Object class is superclass of string class and class A at same level.
-there is also no parent child-relation between string class and class A
-when we will pass null arguments for calling m3() method, we have created ambiguous situation
for compiler that cannot determine which method to call because all three methods are exact matches for our call
-therefore compiler complains of an error that the call is ambiguous and it will generate compile-time-error
----------------------
Note: an overloaded method cannot be ambiguous its own . it only become ambiguous if you create an ambiguous situation
 */
        Overload3 o3=new Overload3();
        o3.msg(new Object());  //exact matched to call m3() method  to object with Object type arguments
        o3.msg("Narsing Patil");  //exact matched to call m3() method with String type arguments
        o3.msg(new Overload3()); //exact match to call m3() method with object type argument

        o3.msg(new String());
        o3.msg(10);   //primitives are converted to object for wrapper Integer type
        //o3.msg(new Integer(0));  // depricated
        Overload4 o4=new Overload4();

        //o4.msg1(null);
          /*create a ambiguous situation for the compiler to call
          output: the method msg1(Object is ambiguous) for the type Overload4
           */

        Overload5 o5=new Overload5();
          byte b=5;
          o5.m5(b); // actual parametr need is short,first call to byte , if byte is not present choose smaller data type i.e short automatic smaller one if value is within range
          o5.m5(10); // call int version which int-> Integer wrapper if int not available but Integer is available
          o5.m5("10"); //call string version "10" is not a number its a string
          o5.m5(null);   //Object and String are both call has null valid but , it will choose child specific methods
        //since every class is extends to Object class  for example class A and class B  which extends Object class by default but if A and B are not extends there is no relation between those class create casting exception
          o5.m5(new Object());  //use Object specific object call,it found in object class otherwise it will show compile time error
        /*
        1.when we call m5() method with byte arguments, there is no m5() definition that will take byte as an arguments
        since the smaller data type in size is short than int data type which is large size as comparison to short,
        the compiler will promote byte to short, the result will short
        2.in second method call, an exact match is found to call m5() with int arguments
        3.the third method call is m1(i) where i is type of an integer there is one int type arguments
        if int parameter is not present int automaticllay convert to Integer if Integer if Integer is also not the compiler automatically/implicitly  upcast , not downcast  so m5() will be consider
        4.in the fourth call exact match is found with the string arguments
        5. the last method call is m1(null) since null is valid for both Object and String
        so which method will be called because string is child class of object class
        */
        Overload6 o6=new Overload6();

/*
📌 Method 1: msg(long a, int b)
Argument 1: 10 → int → needs to widen to long ✅
Argument 2: 11 → int → matches int exactly ✅
✔️ So Method 1 requires widening the first argument.

📌 Method 2: msg(int a, long b)
Argument 1: 10 → int → matches int exactly ✅
Argument 2: 11 → int → needs to widen to long ✅
✔️ So Method 2 requires widening the second argument.

o6.msg2(13,38);  // these methods are ambiguous for type overload
o6.msg2(38,13);
✅ Final Answer:
The code will not compile because the second method call msg(10, 11); is ambiguous — both overloaded versions are equally good candidates after type promotion.
✅ Fix?
*/
        o6.msg2(13,38L);
        o6.msg2(38L,13);

 /*
 null is a valid value for any reference type, including arrays.
You have two overloaded methods:
test(int[] intArr)
test(char[] charArr)
The call test(null) passes null, which could match either of the two methods because both accept array reference types.
-------------------------------------------
❗ Ambiguity:
--------------
The compiler cannot determine which method to choose, because both are equally specific.
Neither int[] nor char[] is more specific than the other when null is passed.
------------------------------------------
This causes a:
Compilation Error: reference to test is ambiguous
-------------------------
💡 Fix Options:
If you want to resolve the ambiguity, cast the null to the desired type:
test((int[]) null);   // prints: int array
test((char[]) null);  // prints: char array
  */

        Overload7 o7=new Overload7();
         o7.test((int []) null);
         o7.test((char []) null);

         Overload8 o8=new Overload8();
        System.out.println("passing the null values execute more specific Integer null---------");
         o8.test(null);
        System.out.println("Passing the integer will consider  int parameter ");
         o8.test(10);
 /*
"To print Number, I need to pass which?"
-------------------------------------
You need to pass something that is a Number, but not an Integer,
so it doesn't match the test(Integer) method.
*/

        System.out.println("null value cast to number will print number----------");
        o8.test((Number) null);               // prints: Number
      //  o8.test(new Float(5.5f));          // float constructor is Deprecated




//Object class is the superclass of Number whereas Number is parent class of Integer.
// Thus, Integer is a child class. Therefore, the result is an Integer.

        System.out.println("using valueOf constructor method------------------------------------------------------------------------------");

        Float f = Float.valueOf(5.5f);
        o8.test(f);               // Still prints: Number
        o8.test(5.5f);        // Still works
        System.out.println("passing number class using valueOf method will print Number only according to hierarchy-------------------------------------------------------------------------------");
        /*
        A valueOf() method is a static factory method, typically used to return an instance — sometimes reusing an existing one (like from a cache),
        instead of creating a new object every time.
         */
        o8.test(Byte.valueOf((byte) 1));
        o8.test(Short.valueOf((short) 2));
        o8.test(Integer.valueOf(3));
        o8.test(Long.valueOf(4L));
        o8.test(Float.valueOf(5.5f));
        o8.test(Double.valueOf(6.6));
        o8.test(new java.math.BigDecimal("7.7"));
        o8.test(new java.math.BigInteger("123456"));
        o8.test((Number) null);

        /*

  |------- Object
  └── Number
        ├── Byte
        ├── Short
        ├── Integer
        ├── Long
        ├── Float
        ├── Double
        ├── BigInteger (from java.math)
        └── BigDecimal (from java.math)
-----------------------------------------------------------------------------------
| Wrapper Class | Primitive Type | Package     | Extends  | Example Code                   |
| ------------- | -------------- | ----------- | -------- | ------------------------------ |
| `Byte`        | `byte`         | `java.lang` | `Number` | `Byte.valueOf((byte) 1)`       |
| `Short`       | `short`        | `java.lang` | `Number` | `Short.valueOf((short) 2)`     |
| `Integer`     | `int`          | `java.lang` | `Number` | `Integer.valueOf(3)`           |
| `Long`        | `long`         | `java.lang` | `Number` | `Long.valueOf(4L)`             |
| `Float`       | `float`        | `java.lang` | `Number` | `Float.valueOf(5.5f)`          |
| `Double`      | `double`       | `java.lang` | `Number` | `Double.valueOf(6.6)`          |
| `BigInteger`  | —              | `java.math` | `Number` | `new BigInteger("123456789")`  |
| `BigDecimal`  | —              | `java.math` | `Number` | `new BigDecimal("12345.6789")` |
|------------------------------------------------------------------------------------------|
🔍 Diagram View
--------------------------------------------------------------
        Object
          │
        Number
   ┌────┬────┬────┬────┬────┬─────────┬─────────┐
 Byte Short Int  Long Float Double BigInt  BigDec
----------------------------------------------------------------
All of them:
Inherit methods like intValue(), doubleValue()
Can be passed to test(Number n) in your example
-------------------------
Constructors for these wrappers (like new Integer(...)) are deprecated since Java 9.

  */

        Overload9 o9=new Overload9();
        System.out.println("call varags with no args which call the more specific type that is char ");

/*
Java cannot decide which one to call, because:
-------------------------------
Both char... and byte...,short... can accept zero arguments (an empty array).
There’s no way for Java to decide which one is more specific for zero arguments.
Neither char,short nor byte is a subtype of the other, and neither is more specific.
Therefore, the call is ambiguous.
*/
        o9.test1();                         // prints: Char varargs if short and byte varags absent  beacause it creates the ambiguity,choose more specific type
        o9.test1(12);                   // prints: Integer wrapper using automatic type conversion
        o9.test1('a');                 // prints: Int (because 'a' is widened to int)
         o9.test1((int)'a');               // prints: Char varargs


        o9.test1((byte)1);               // prints: byte varargs
        o9.test1('a');              // prints: char varargs
        o9.test1((short)1);            // prints: short varargs
        o9.test1(10000);       // prints: int varargs

        o9.test();                  // prints: double varargs (most general)
        o9.test(10);               // prints: long varargs
        o9.test(10.5f);             // prints: float varargs
        o9.test(10.5);              // prints: double varargs

/*
✅ Java Overload Resolution Rules (simplified):
When choosing between overloaded methods:------------------------------------------------
1.Exact match preferred
2.Then widening (e.g., int → long)
3.Then autoboxing (e.g., int → Integer)
4.Then varargs (least preferred overall)
Among varargs: the more specific type wins

🔍 So why is char more specific than int?-----------------------------------------------------
Because:
char can be automatically widened to int, but not the other way around.
That makes char a narrower, more specific type than int.
So:
char → int ✅
int → char ❌
Therefore, char... is more specific than int...
---------------------------------------------------------------
Because char is more specific than int, and Java prefers the more specific varargs method
when no arguments are passed and both are valid.
--------
✔ Because:----------------------------------------------------
Both int... and char... can accept zero arguments (test()).
But char is more specific, so Java picks test(char... c).

🔍 Why is char more specific?----------------------------------------------------
In overload resolution:
A method is more specific if all arguments accepted by it can be passed to the other method without casting or conversion, but not vice versa.
So:
Every char can be passed to an int method (via widening).
But not every int can be passed to a char method (some ints are out of range).
==========================================================================================================

Question-1).Does int... participate in ambiguity when calling with no arguments?
---------------------------
No, it generally does not cause ambiguity with those others when you call the method with no arguments.
Why?
When calling with no arguments, all varargs methods (byte..., char..., short..., and int...) are applicable.
But Java prefers the widest primitive varargs type, and int... is considered more general
than byte..., char..., or short....
So, if int... is present along with byte..., char..., and/or short..., calling the method with no args will resolve to int....

*/

    }
 }
