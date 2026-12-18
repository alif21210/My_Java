public abstract class B {
    int a;
    int b;

    public B(int a, int b) {
        this.a = a;
        this.b = b;
    }

    void display(){
        System.out.println("Hello from class abstract");
    }

    abstract void sum();
}




