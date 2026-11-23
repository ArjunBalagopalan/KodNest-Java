
class Printer implements Runnable {

    @Override
    synchronized public void run() {
        try {
            String threadName = Thread.currentThread().getName();
            System.out.println(threadName + " Started Using the Printer");
            Thread.sleep(3000);
            System.out.println(threadName + " is Using the Printer");
            Thread.sleep(3000);
            System.out.println(threadName + " Finished Using the Printer");
            Thread.sleep(3000);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
