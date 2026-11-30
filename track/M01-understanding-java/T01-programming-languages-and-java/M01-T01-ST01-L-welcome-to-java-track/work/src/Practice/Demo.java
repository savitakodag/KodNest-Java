
class Demo extends Thread {

    public void run() {
        System.out.println("Thread is running");
    }
}

public class Main {

    public static void main(String[] args) {

        Demo d = new Demo();

        d.start();
    }
}
