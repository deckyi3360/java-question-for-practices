public class SurveyAnalyzer {
    public static void main(String[] args) {
        // Survey responses
        int[] responses = {5, 4, 3, 5, 2, 1, 4, 5, 3, 2};
        // Frequency array
        int[] freq = new int[6];
        // Count occurrences
        for (int r : responses) {
            freq[r]++;
        }
        // Display results
        for (int i = 1; i <= 5; i++) {
            System.out.println("Rating " + i + ": " + freq[i]);
        }
    }
}
