public class TestThread {
    public static void main(String[] args) {
        OddThread oddNumbers = new OddThread();
        EvenThread evenNumbers = new EvenThread();

        System.out.println("Generator starting!");

        oddNumbers.start();

        try {
            oddNumbers.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        evenNumbers.start();
    }
}