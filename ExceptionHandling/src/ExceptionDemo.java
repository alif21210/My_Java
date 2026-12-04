import java.lang.reflect.Array;

public class ExceptionDemo {
    static void main() {

        try{
//            int x = 10;
//            int y = 0;
//            int result = x/y;
//            System.out.println("Result: "+result);

//            int[] arr = new int[4];
//            arr[5] = 1;

//            String name = null;
//            System.out.println(name.length());

              int[] crr = new int[-5];

        } catch(ArithmeticException r){
            System.out.println("Arithmetic Exception: "+r);
        } catch(ArrayIndexOutOfBoundsException a){
            System.out.println("Array Index Exception: "+a);
        } catch(NullPointerException n){
            System.out.println("Null point exception: "+n);
        } catch(NegativeArraySizeException ne){
            System.out.println("Negative error: "+ne);
            System.out.println("Message: "+ne.getMessage());
        }
        catch(Exception e){
            System.out.println("Exception: "+e);
        }

        finally {
            System.out.println("Last line of the program");
        }

    }
}
