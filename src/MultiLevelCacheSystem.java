import java.util.*;

public class MultiLevelCacheSystem {

    static LinkedHashMap<String, String> L1 = new LinkedHashMap<>(10,0.75f,true);
    static HashMap<String, String> L2 = new HashMap<>();
    static HashMap<String, String> DB = new HashMap<>();

    public static String getVideo(String id) {

        if (L1.containsKey(id)) return "L1 HIT";

        if (L2.containsKey(id)) {
            L1.put(id, L2.get(id));
            return "L2 HIT";
        }

        if (DB.containsKey(id)) {
            L2.put(id, DB.get(id));
            return "DB HIT";
        }

        return "NOT FOUND";
    }

    public static void main(String[] args) {

        DB.put("video1", "data");

        System.out.println(getVideo("video1"));
        System.out.println(getVideo("video1"));
    }
}