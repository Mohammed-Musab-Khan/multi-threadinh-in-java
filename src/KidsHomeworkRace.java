// A simple program to show Multithreading in Java
// Example: Two kids doing homework at the same time (threads)

class Homework extends Thread {
    private String studentName;

    // Constructor to set name
    Homework(String name) {
        this.studentName = name;
    }

    // This method will run in a separate thread
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(studentName + " is solving question " + i);
            try {
                Thread.sleep(500); // pause for half a second (like taking time to think)
            } catch (InterruptedException e) {
                System.out.println(studentName + " got disturbed!");
            }
        }
        System.out.println(studentName + " has finished homework!");
    }
}

public class KidsHomeworkRace {
    public static void main(String[] args) {
        // Create two kids (two threads)
        Homework kid1 = new Homework("Ali");
        Homework kid2 = new Homework("Sara");

        // Start both kids at the same time
        kid1.start();
        kid2.start();
    }
}
