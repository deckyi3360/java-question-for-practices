public class Main {
    public static void main(String[] args) {
        // Creating objects
        Searchable book1 = new EBook("Java Programming Basics");
        Searchable book2 = new PhysicalBook("Advanced Data Structures");
        // Searching
        book1.search("java");
        book2.search("java");
        System.out.println();
        book1.search("data");
        book2.search("data");
    }
}
