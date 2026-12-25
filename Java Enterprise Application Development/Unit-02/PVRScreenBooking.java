class PVR extends Thread {

    static int availableSeats = 80;

    int seatsRequired;

    PVR(String name, int seatsRequired) {
        super(name);
        this.seatsRequired = seatsRequired;
    }

    public synchronized void bookSeats() {
        System.out.println(getName() + " is trying to book " + seatsRequired + " seats.");

        if (availableSeats >= seatsRequired) {
            System.out.println(getName() + " is booking seats...");

            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                System.out.println(e);
            }

            availableSeats -= seatsRequired;

            System.out.println(getName() + " successfully booked "
                    + seatsRequired + " seats.");
            System.out.println("Available seats: " + availableSeats);
        } else {
            System.out.println(getName() + " cannot book seats.");
            System.out.println("Only " + availableSeats + " seats are available.");
        }
    }

    public void run() {
        bookSeats();
    }
}

public class PVRScreenBooking {
    public static void main(String[] args) {
        System.out.print("Movie 'BAHUBALI' is screening ");
        PVR user1 = new PVR("User 1", 10);
        PVR user2 = new PVR("User 2", 20);
        PVR user3 = new PVR("User 3", 15);
        PVR user4 = new PVR("User 4", 50);

        user1.start();
        user2.start();
        user3.start();
        user4.start();
    }
}

