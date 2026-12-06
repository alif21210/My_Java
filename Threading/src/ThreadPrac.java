public class ThreadPrac {

    static void method1(){
        while(true)
        {
            System.out.println("Hello");
        }
    }

    static void method2(){
        while(true)
        {
            System.out.println("World");
        }
    }

    static void main() {
        method1();
        method2();
    }

}
