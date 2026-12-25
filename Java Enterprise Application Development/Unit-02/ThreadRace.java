class ThreadTrack extends Thread {

    @Override
    public void run() {

        for (int i = 1; i <= 3; i++) {
            System.out.println(getName() + " finished Round " + i);

//            try {
//                sleep(3000);
//            } catch (InterruptedException e) {
//                e.printStackTrace();
//            }
        }
    }
}

public class ThreadRace {

    public static void main(String[] args) {

        ThreadTrack t1 = new ThreadTrack();
        t1.setName("Katti");

        ThreadTrack t2 = new ThreadTrack();
        t2.setName("Dilip");

        ThreadTrack t3 = new ThreadTrack();
        t3.setName("Tamal");

        t1.start();
        t2.start();
        t3.start();

        try {
            t1.join();
            t2.join();
            t3.join();
        } catch (InterruptedException e) {
//            e.printStackTrace();
            System.out.println("Error" + e);
        }

        System.out.println("All threads finished");
    }
}