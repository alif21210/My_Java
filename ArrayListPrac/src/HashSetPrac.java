import java.util.HashSet;
public class HashSetPrac {
    static void main(String args[]) {
        HashSet<String>s = new HashSet<>();
        for(int i=0; i<args.length; i++){
            if(!s.add(args[i])){
                System.out.println("Duplicated detected: "+args[i]);
            }
        }

        System.out.println(s.size()+" distinct words detected: "+s);
    }
}
