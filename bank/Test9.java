//10) Write a program with different type constructor object.
class Student{
    int id;
    String name;
    //default constructor (auto-provided if not written)
    //but we can explicitly write the default constructor

    Student(){
        System.out.println("Default no-arg constructor called");
        id=0;
        name="unknown";
    }
    //parameterised constructor
    Student(int id,String name){
        System.out.println("Parameterise constructor called");
        this.id=id;
        this.name=name;
    }
    //copy constructor
    Student(Student s){
        System.out.println("copy constructor called");
        this.id=s.id;
        this.name=s.name;
    }
    void display(){
        System.out.println("ID:"+id+",Name:"+name);
    }
}
public class Test9 {
    public static void main(String[] args) {
        //use no argument constructor
        Student s1=new Student();
        s1.display();

        //using parameterised constructor
        Student s2=new Student(101,"Narsing");
        s2.display();

        Student s3=new Student(s2);
        s3.display();
    }
/*output:
Default no-arg constructor called
ID:0,Name:unknown
Parameterise constructor called
ID:101,Name:Narsing
copy constructor called
ID:101,Name:Narsing
 */
}
