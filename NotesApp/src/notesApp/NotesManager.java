package notesApp;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class NotesManager {
	private static final String FILE_NAME = "notes.txt";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<String> notes = new ArrayList<>();

        // Load existing notes from the file
        notes = readNotesFromFile();

        while (true) {
            System.out.println("\nNotes Manager");
            System.out.println("1. Add a Note");
            System.out.println("2. View Notes");
            System.out.println("3. Save Notes");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter your note: ");
                    String note = scanner.nextLine();
                    notes.add(note);
                    System.out.println("Note added.");
                    break;
                case 2:
                    System.out.println("\nYour Notes:");
                    for (int i = 0; i < notes.size(); i++) {
                        System.out.println((i + 1) + ". " + notes.get(i));
                    }
                    break;
                case 3:
                    writeNotesToFile(notes);
                    System.out.println("Notes saved to " + FILE_NAME);
                    break;
                case 4:
                    System.out.println("Exiting...");
                    scanner.close();
                    System.exit(0);
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }

    // Method to read notes from file
    private static List<String> readNotesFromFile() {
        List<String> notes = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                notes.add(line);
            }
        } catch (FileNotFoundException e) {
            // File doesn't exist yet, no worries
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
        return notes;
    }

    // Method to write notes to file
    private static void writeNotesToFile(List<String> notes) {
        try (FileWriter fw = new FileWriter(FILE_NAME)) {
            for (String note : notes) {
                fw.write(note + System.lineSeparator());
            }
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }
}
