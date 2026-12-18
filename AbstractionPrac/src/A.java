public class A extends B{
    int c;

    public A(int a, int b, int c) {
        super(a, b);
        this.c = c;
    }

    void sum(){
        System.out.println("Sum a+b: "+(a+b));

    }
}