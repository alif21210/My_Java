public class Practice1 {

    static void vaildAge(int a){
        if(a<18){
            throw new RuntimeException("Age should be greater than 18");
        }
    }


    public static void main() {
         int age = 15;

        try{
            vaildAge(age);
        }
        catch(Exception e){
            System.out.println(e);
        }
    }
}
