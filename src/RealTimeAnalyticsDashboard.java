import java.util.*;

public class RealTimeAnalyticsDashboard {

    static HashMap<String, Integer> pageViews = new HashMap<>();
    static HashMap<String, Set<String>> uniqueVisitors = new HashMap<>();
    static HashMap<String, Integer> sources = new HashMap<>();

    public static void processEvent(String url, String user, String source) {

        pageViews.put(url, pageViews.getOrDefault(url, 0) + 1);

        uniqueVisitors.putIfAbsent(url, new HashSet<>());
        uniqueVisitors.get(url).add(user);

        sources.put(source, sources.getOrDefault(source, 0) + 1);
    }

    public static void main(String[] args) {

        processEvent("/news", "user1", "google");
        processEvent("/news", "user2", "facebook");
        processEvent("/sports", "user3", "google");

        System.out.println(pageViews);
        System.out.println(uniqueVisitors);
        System.out.println(sources);
    }
}