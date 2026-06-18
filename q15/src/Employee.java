import java.util.ArrayList;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
// Base class
abstract class Employee {
    String name;
    Employee(String name) {
        this.name = name;
    }
    abstract double calculatePay();
}
