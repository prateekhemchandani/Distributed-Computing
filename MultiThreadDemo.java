class MyThread extends Thread {

    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Thread " + getName() + " → " + i);
            try {
                Thread.sleep(500); // pause
            } catch (Exception e) {}
        }
    }
}

public class MultiThreadDemo {

    public static void main(String[] args) {

        MyThread t1 = new MyThread();
        MyThread t2 = new MyThread();

        t1.start();
        t2.start();  
    }
}