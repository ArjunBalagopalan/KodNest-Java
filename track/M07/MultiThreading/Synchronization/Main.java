
public class Main {

    public static void main(String[] args) {
        Printer pr = new Printer();

        Thread t1 = new Thread(pr);
        Thread t2 = new Thread(pr);
        Thread t3 = new Thread(pr);

        t1.setName("Java Developer");
        t2.setName("C# Developer");
        t3.setName("Python Developer");

        t1.start();
        t2.start();
        t3.start();

        try {
            t1.join();
            t2.join();
            t3.join();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
