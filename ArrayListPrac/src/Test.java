import java.util.ArrayList;

public class Test {
    static void main() {
        ArrayList<Integer> arrL = new ArrayList<>(2);

        arrL.add(19);
        arrL.add(20);

        System.out.println(arrL);
        System.out.println(arrL.get(0));
        System.out.println(arrL.get(1));
        System.out.println(arrL.size());

        ArrayList<String> arrL1 = new ArrayList<>(2);
        arrL1.add("Mehedi");
        arrL1.add("Hasan");

        System.out.println(arrL1);
        System.out.println(arrL1.get(0));
        System.out.println(arrL1.get(1));

        arrL1.set(0, "Alif");
        System.out.println(arrL1.get(0));

        arrL1.remove(0);
        System.out.println(arrL1);
        arrL1.clear();
        System.out.println(arrL1);

    }
}
