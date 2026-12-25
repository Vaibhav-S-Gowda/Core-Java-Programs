class Championship extends Thread {
    public void run() {
        try {
            lap();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void lap() throws Exception{

        for (int i = 1; i <= 5; i++) {
            System.out.println("Car "+ getName() + " finished lap " + i);
            Thread.sleep(2000);
        }
    }
}

public class FormulaCarRace {
    public static void main(String[] args) {
        Thread car1 = new Championship();
        Thread car2 = new Championship();
        Thread car3 = new Championship();
        Thread car4 = new Championship();

        car1.setName("Porsche");
        car2.setName("BMW");
        car3.setName("Bentley");
        car4.setName("Ferrari");

        car1.start();
        car2.start();
        car3.start();
        car4.start();
    }
}
