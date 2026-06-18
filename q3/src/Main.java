// Main class
public class Main {

    // Method to check eligibility
    static void checkEligibility(int age) throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("Age " + age + " is not eligible for voting. Minimum age is 18.");
        } else {
            System.out.println("Eligible for voting. Age: " + age);
        }
    }

    public static void main(String[] args) {

        // Test cases
        int[] ages = {16, 18, 25};

        for (int age : ages) {
            try {
                System.out.println("\nChecking age: " + age);
                checkEligibility(age);
            } catch (InvalidAgeException e) {
                System.out.println("Exception caught: " + e.getMessage());
            }
        }

        System.out.println("\nProgram finished successfully.");
    }
}