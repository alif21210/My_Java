

public class Practice2 {
    static void checkAge(int age) throws AgeUnderEighteen{
        if(age<18){
            throw new AgeUnderEighteen("Age not vaild");
        }
        else{
            System.out.println("Age is vaid");
        }
    }

    static void main() {
        int age = 17;
        try{
            checkAge(age);
        }
        catch(Exception e){
            System.out.println(e);
        }
    }
}
