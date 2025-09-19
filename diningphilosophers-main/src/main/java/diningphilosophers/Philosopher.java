package diningphilosophers;

import java.util.Random;

public class Philosopher extends Thread {
    private final static int delai = 1000;
    private final ChopStick myLeftStick;
    private final ChopStick myRightStick;
    private boolean running = true;
    private int mealCount = 0;

    public Philosopher(String name, ChopStick left, ChopStick right) {
        super(name);
        myLeftStick = left;
        myRightStick = right;
    }

    private void think() throws InterruptedException {
        System.out.println("M."+this.getName()+" pense... ");
        sleep(delai+new Random().nextInt(delai+1));
        System.out.println("M."+this.getName()+" arrête de penser");
    }

    private void eat() throws InterruptedException {
        System.out.println("M."+this.getName() + " mange...");
        sleep(delai+new Random().nextInt(delai+1));
    }

  
    @Override
public void run() {
    Random rand = new Random();
    while (running) {
        try {
            think();

            // protocole à 2 phases : toujours la plus petite baguette d'abord
            ChopStick first = myLeftStick.hashCode() < myRightStick.hashCode() ? myLeftStick : myRightStick;
            ChopStick second = (first == myLeftStick) ? myRightStick : myLeftStick;

            first.take();
            second.take();

            eat();
            mealCount++;
            System.out.println("M."+this.getName() + " mange pour la "+ this.mealCount);

            first.release();
            second.release();

            // Pause courte aléatoire pour équilibrer les philosophes
            sleep(rand.nextInt(100));  // 0 à 100 ms
        } catch (InterruptedException ex) {
            break;
        }
    }
}


    public void leaveTable() {
        running = false;
    }
}
