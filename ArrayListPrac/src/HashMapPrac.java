import java.util.HashMap;
import java.util.Scanner;

public class HashMapPrac {
    static void main() {

        HashMap<Integer, String> s = new HashMap<>();
        s.put(1, "alif");
        s.put(2, "mehedi");
        s.put(3, "hasan");

        System.out.println(s.get(1));
        System.out.println(s.get(2));
        System.out.println(s.get(3));

        System.out.println(s);

        for(int i=1; i<=s.size(); i++){
            System.out.println(s.get(i));
        }
    }
}
