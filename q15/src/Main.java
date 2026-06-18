import java.util.ArrayList;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
public class Main {
    public static void main(String[] args) {
        // ArrayList to store employees
        ArrayList<Employee> staff = new ArrayList<>();
        staff.add(new FullTime("Aarav", 50000));
        staff.add(new FullTime("Sita", 60000));
        staff.add(new Contractor("Ram", 500, 40));
        staff.add(new Contractor("Nita", 700, 30));
        // Write payroll report to file
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter("payroll_report.txt"));
            writer.write("PAYROLL REPORT\n");
            writer.write("====================\n\n");

            for (Employee e : staff) {
                double pay = e.calculatePay();

                writer.write("Name: " + e.name + "\n");
                writer.write("Pay: " + pay + "\n");
                writer.write("--------------------\n");
            }
            writer.close();
            System.out.println("Payroll report generated successfully.");
        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
        }
    }
}
