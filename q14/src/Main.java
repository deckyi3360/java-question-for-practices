import java.io.File;
import java.io.FileWriter;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {

    // Method to read config file
    static void readConfig() throws FileNotFoundException {
        File file = new File("config.txt");
        Scanner sc = new Scanner(file);

        System.out.println("Reading config file...");
        while (sc.hasNextLine()) {
            System.out.println(sc.nextLine());
        }

        sc.close();
    }

    // Method to create default config file
    static void createDefaultConfig() {
        try {
            FileWriter writer = new FileWriter("config.txt");

            writer.write("app_name=MyApp\n");
            writer.write("version=1.0\n");
            writer.write("mode=default\n");

            writer.close();

            System.out.println("Default config file created successfully.");
        } catch (Exception e) {
            System.out.println("Error creating config file: " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        try {
            readConfig();
        } catch (FileNotFoundException e) {
            System.out.println("config.txt not found!");
            createDefaultConfig();
        }

        System.out.println("Program continues...");
    }
}
