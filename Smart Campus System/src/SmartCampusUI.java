import java.util.*;
import java.io.*; // Import for File Handling

public class SmartCampusUI {
    static ArrayList<StudentProfile> dbRecords = new ArrayList<>();
    static final String FILE_NAME = "students.txt"; // File to store data

    public static void main(String[] args) {
        loadFromFile(); // Load data when program starts

        try (Scanner input = new Scanner(System.in)) {
            while (true) {
                System.out.println("\n===== GNC COLLEGE  CAMPUS PORTAL =====");
                System.out.println("1. Create New Profile");
                System.out.println("2. Display All Records");
                System.out.println("3. Enroll Student (Async)");
                System.out.println("4. Search Student");
                System.out.println("5. Exit & Save"); // Save on Exit
                System.out.print("Action: ");

                try {
                    int action = input.nextInt();
                    input.nextLine();

                    if (action == 1) {
                        System.out.print("Enter Roll Number: ");
                        int r = input.nextInt();
                        input.nextLine();
                        System.out.print("Enter Full Name: ");
                        String n = input.nextLine();
                        System.out.print("Enter Official Email: ");
                        String e = input.nextLine();

                        dbRecords.add(new StudentProfile(r, n, e));
                        saveToFile(); // Save immediately after adding
                        System.out.println("Profile saved to database.");

                    } else if (action == 2) {
                        System.out.println("\n--- Current Database ---");
                        if (dbRecords.isEmpty())
                            System.out.println("No records found.");
                        for (StudentProfile sp : dbRecords)
                            System.out.println(sp);

                    } else if (action == 5) {
                        saveToFile(); // Ensure data is saved before closing
                        System.out.println("Data synced with file. Goodbye!");
                        break;
                    }
                    // ... (keep other cases same)
                } catch (Exception e) {
                    System.out.println("Error occurred.");
                    input.nextLine();
                }
            }
        }
    }

    // Method to Save data to a Text File
    public static void saveToFile() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (StudentProfile sp : dbRecords) {
                writer.println(sp.rollNum + "," + sp.fullName + "," + sp.contactEmail);
            }
        } catch (IOException e) {
            System.out.println("Error saving to file.");
        }
    }

    // Method to Load data from Text File when program opens
    public static void loadFromFile() {
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 3) {
                    dbRecords.add(new StudentProfile(Integer.parseInt(parts[0]), parts[1], parts[2]));
                }
            }
        } catch (FileNotFoundException e) {
            // No file yet, it's okay for the first run
        } catch (IOException e) {
            System.out.println("Error loading data.");
        }
    }
}