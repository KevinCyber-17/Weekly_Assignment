import java.util.concurrent.ConcurrentHashMap;

class TokenBucket {
    private int tokens;
    private final int maxTokens;
    private final double refillRate; // tokens per second
    private long lastRefillTime;

    public TokenBucket(int maxTokens, double refillRate) {
        this.maxTokens = maxTokens;
        this.refillRate = refillRate;
        this.tokens = maxTokens;
        this.lastRefillTime = System.currentTimeMillis();
    }

    // Refill tokens based on elapsed time
    private void refill() {
        long now = System.currentTimeMillis();
        double tokensToAdd = (now - lastRefillTime) / 1000.0 * refillRate;

        if (tokensToAdd > 0) {
            tokens = Math.min(maxTokens, tokens + (int) tokensToAdd);
            lastRefillTime = now;
        }
    }

    // Check and consume token
    public synchronized boolean allowRequest() {
        refill();

        if (tokens > 0) {
            tokens--;
            return true;
        }
        return false;
    }

    public synchronized int getRemainingTokens() {
        refill();
        return tokens;
    }

    public int getMaxTokens() {
        return maxTokens;
    }
}

class RateLimiter {

    // Hash table for client tracking
    private ConcurrentHashMap<String, TokenBucket> clientBuckets = new ConcurrentHashMap<>();

    private static final int MAX_REQUESTS = 1000;
    private static final int WINDOW_SECONDS = 3600;

    private TokenBucket createBucket() {
        double refillRate = (double) MAX_REQUESTS / WINDOW_SECONDS;
        return new TokenBucket(MAX_REQUESTS, refillRate);
    }

    public String checkRateLimit(String clientId) {

        clientBuckets.putIfAbsent(clientId, createBucket());

        TokenBucket bucket = clientBuckets.get(clientId);

        if (bucket.allowRequest()) {
            int remaining = bucket.getRemainingTokens();
            return "Allowed (" + remaining + " requests remaining)";
        } else {
            return "Denied (0 requests remaining, retry later)";
        }
    }

    public String getRateLimitStatus(String clientId) {

        TokenBucket bucket = clientBuckets.get(clientId);

        if (bucket == null) {
            return "{used: 0, limit: 1000}";
        }

        int remaining = bucket.getRemainingTokens();
        int used = bucket.getMaxTokens() - remaining;

        return "{used: " + used + ", limit: " + bucket.getMaxTokens() + "}";
    }
}

public class DistributedRateLimiterDemo {

    public static void main(String[] args) {

        RateLimiter limiter = new RateLimiter();
        String clientId = "abc123";

        for (int i = 0; i < 5; i++) {
            System.out.println(limiter.checkRateLimit(clientId));
        }

        System.out.println(limiter.getRateLimitStatus(clientId));
    }
}