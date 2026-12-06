public class MyRunnable implements Runnable{

    public void run()
    {
        while(true){
            System.out.println("Hello");
        }
    }

    static void main() {
        MyRunnable obj = new MyRunnable();
        Thread t = new Thread(obj);
        t.start();

        while(true){
            System.out.println("World");
        }
    }
}
