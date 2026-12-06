
import java.util.ArrayList;

public class StreamApi {

    public static void main(String[] args) {
        ArrayList<Integer> al = new ArrayList<>();

        al.add(10);
        al.add(20);
        al.add(30);
        al.add(40);
        al.add(50);

        System.out.println(al);

        System.out.println("Mapping In Stream");

        al.stream().
                map(num -> num + 10)
                .forEach(num -> System.out.println(num));

        System.out.println("Filtering In Stream");

        al.stream()
                .filter(num -> num > 20)
                .forEach(num -> System.out.println(num));

        System.out.println(al);
    }
}
