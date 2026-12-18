import java.util.HashSet;
import java.util.Scanner;

public class HashSetPrac1 {
    static void main(String args[]) {
        HashSet<String> s = new HashSet<>();
        Scanner input = new Scanner(System.in);
        System.out.print("Enter your number: ");
        int n = input.nextInt();

        for(int i=0; i<n; i++){
            s.add(input.next());
        }



        for(String value : s){
            System.out.println(value);
        }
    }
}
