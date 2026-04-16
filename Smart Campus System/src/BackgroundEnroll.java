/**
 * This class handles the enrollment process in a separate thread.
 * Requirement: Multithreading/Asynchronous processing.
 */
public class BackgroundEnroll extends Thread {
    private String nameOfStudent;
    private String nameOfCourse;

    // Passing student and course details to the thread
    public BackgroundEnroll(String n, String c) {
        this.nameOfStudent = n;
        this.nameOfCourse = c;
    }

    @Override
    public void run() {
        try {
            // Simulating background system work
            System.out.println("\n[LOG] Initializing secure enrollment for " + nameOfStudent + "...");

            // Thread sleeps for 1.5 seconds to simulate processing time
            Thread.sleep(1500);

            System.out.println("[SUCCESS] " + nameOfStudent + " has been registered for " + nameOfCourse + "!");
        } catch (Exception err) {
            // Handling potential thread interruptions
            System.out.println("System Busy: " + err.getMessage());
        }
    }
}