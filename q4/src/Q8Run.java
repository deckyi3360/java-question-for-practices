public class Q8Run {
    static void main(String[] args) {
        Electronics[] inventory = {
                new Electronics(1000),
                new Electronics(500),
                new Electronics(100)
        };
        for (Electronics e: inventory){
            e.applyDiscount(10.0);
        }
        for (Electronics e: inventory){
            e.display();
        }
    }
}
