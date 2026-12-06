public class MyThread extends Thread {

    public void run(){
        while(true){
            System.out.println("Hello");
        }
    }

    static void main() {
        MyThread t = new MyThread();
        t.start();
        while(true){
            System.out.println("World");
        }
    }
}
