import java.util.*;

public class FlashSaleInventoryManager {

    private static HashMap<String, Integer> stock = new HashMap<>();
    private static Queue<Integer> waitingList = new LinkedList<>();

    public static synchronized void purchase(String product, int userId) {
        int available = stock.getOrDefault(product, 0);

        if (available > 0) {
            stock.put(product, available - 1);
            System.out.println("User " + userId + " purchased. Remaining: " + (available - 1));
        } else {
            waitingList.add(userId);
            System.out.println("User " + userId + " added to waiting list.");
        }
    }

    public static void main(String[] args) {
        stock.put("IPHONE15", 3);

        purchase("IPHONE15", 101);
        purchase("IPHONE15", 102);
        purchase("IPHONE15", 103);
        purchase("IPHONE15", 104);
    }
}