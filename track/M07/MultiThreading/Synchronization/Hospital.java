
class Hospital implements Runnable {

    String res1 = "Bed";
    String res2 = " Doctor";

    @Override
    public void run() {
        String threadName = Thread.currentThread().getName();

        if (threadName == "Tom") {
            tomTreatment();
        } else {
            jerryTreatment();
        }
    }

    void tomTreatment() {

        try {
            synchronized (res1) {
                System.out.println("Tom has Occuppied " + res1);
                synchronized (res2) {
                    System.out.println("Tom has Admitted to " + res2);
                    Thread.sleep(3000);
                }
                System.out.println("Tom was Released from " + res2);
            }
            System.out.println("Tom released " + res1);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    void jerryTreatment() {
        try {
            synchronized (res1) {
                System.out.println("jerry has Occuppied " + res1);
                synchronized (res2) {
                    System.out.println("jerry has Admitted to " + res2);
                    Thread.sleep(3000);
                }
                System.out.println("jerry was Released from " + res2);
            }
            System.out.println("jerry released " + res1);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
