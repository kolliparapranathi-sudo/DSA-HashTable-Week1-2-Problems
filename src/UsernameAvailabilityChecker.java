import java.util.*;

public class UsernameAvailabilityChecker {

    private static HashMap<String, Integer> users = new HashMap<>();
    private static HashMap<String, Integer> attempts = new HashMap<>();

    public static boolean checkAvailability(String username) {
        attempts.put(username, attempts.getOrDefault(username, 0) + 1);
        return !users.containsKey(username);
    }

    public static List<String> suggestAlternatives(String username) {
        List<String> suggestions = new ArrayList<>();
        suggestions.add(username + "1");
        suggestions.add(username + "2");
        suggestions.add(username.replace("_", "."));
        return suggestions;
    }

    public static String getMostAttempted() {
        String maxUser = "";
        int max = 0;
        for (String u : attempts.keySet()) {
            if (attempts.get(u) > max) {
                max = attempts.get(u);
                maxUser = u;
            }
        }
        return maxUser;
    }

    public static void main(String[] args) {
        users.put("john_doe", 1);

        System.out.println(checkAvailability("john_doe"));
        System.out.println(checkAvailability("jane_smith"));

        System.out.println(suggestAlternatives("john_doe"));
        System.out.println("Most attempted: " + getMostAttempted());
    }
}