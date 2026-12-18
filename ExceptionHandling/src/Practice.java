public class Practice {
    static int meth3(int a, int b) throws Exception{
        int c = a/b;
        return c;
    }

    static void meth2() throws Exception{
        meth3(10, 0);
    }

    static void meth1() throws Exception{
        meth2();
    }

    static void main(){
       try{
           meth1();
       } catch(Exception e){
           System.out.println(e);
       }
    }
}
