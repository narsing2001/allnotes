public class Test7 {
    int x=10;
    int y=20;
    void m1(int a,int b){
        x=a;
        y=b;
    }
    void m2(int x,int y){
        this.x=x;
        this.y=y;
    }
    public static void main(String[] args) {
        Test7 t=new Test7();
        System.out.println("Before m1="+t.x+"..."+t.y);
        t.m1(30,40);
        System.out.println("Before m1="+t.x+"..."+t.y);
        t.m2(50,60);
        System.out.println("Before m1="+t.x+"..."+t.y);

    }
}

/*output:

Before m1=10...20
Before m1=30...40
Before m1=50...60

 */