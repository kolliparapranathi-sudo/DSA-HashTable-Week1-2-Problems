import java.util.*;

class TokenBucket {
    int tokens;
    long lastRefill;

    TokenBucket(int tokens) {
        this.tokens = tokens;
        this.lastRefill = System.currentTimeMillis();
    }
}

public class DistributedRateLimiter {

    static HashMap<String, TokenBucket> clients = new HashMap<>();
    static int LIMIT = 5;

    public static boolean checkRate(String client) {

        clients.putIfAbsent(client, new TokenBucket(LIMIT));

        TokenBucket bucket = clients.get(client);

        if (bucket.tokens > 0) {
            bucket.tokens--;
            return true;
        }

        return false;
    }

    public static void main(String[] args) {

        for (int i = 0; i < 7; i++) {
            System.out.println(checkRate("client1"));
        }
    }
}