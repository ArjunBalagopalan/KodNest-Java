
public class Main1 {

    public static void main(String[] args) {
        Hospital hp = new Hospital();

        Thread t1 = new Thread(hp);
        Thread t2 = new Thread(hp);

        t1.setName("Tom");
        t2.setName("jerry");

        t1.start();
        t2.start();
    }
}
