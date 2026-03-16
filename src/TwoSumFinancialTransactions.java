import java.util.*;

public class TwoSumFinancialTransactions {

    public static void twoSum(int[] arr, int target) {

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int num : arr) {

            int comp = target - num;

            if (map.containsKey(comp)) {
                System.out.println("Pair: " + num + " + " + comp);
                return;
            }

            map.put(num, 1);
        }
    }

    public static void main(String[] args) {

        int[] transactions = {500, 300, 200};

        twoSum(transactions, 500);
    }
}