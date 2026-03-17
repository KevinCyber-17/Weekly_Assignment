import java.util.*;

class VideoData {
    String videoId;
    String content;

    public VideoData(String videoId, String content) {
        this.videoId = videoId;
        this.content = content;
    }
}

// LRU Cache using LinkedHashMap
class LRUCache<K, V> extends LinkedHashMap<K, V> {

    private int capacity;

    public LRUCache(int capacity) {
        super(capacity, 0.75f, true); // access-order
        this.capacity = capacity;
    }

    protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
        return size() > capacity;
    }
}

class MultiLevelCache {

    // L1 Cache (Memory)
    private LRUCache<String, VideoData> L1;

    // L2 Cache (SSD)
    private LRUCache<String, VideoData> L2;

    // L3 Database simulation
    private HashMap<String, VideoData> database;

    // Statistics
    private int L1Hits = 0;
    private int L2Hits = 0;
    private int L3Hits = 0;

    public MultiLevelCache() {
        L1 = new LRUCache<>(10000);
        L2 = new LRUCache<>(100000);
        database = new HashMap<>();
    }

    // Add video to database
    public void addVideoToDatabase(String id, String content) {
        database.put(id, new VideoData(id, content));
    }

    // Get video from cache hierarchy
    public VideoData getVideo(String videoId) {

        // L1 Cache
        if (L1.containsKey(videoId)) {
            L1Hits++;
            System.out.println("L1 Cache HIT (0.5ms)");
            return L1.get(videoId);
        }

        System.out.println("L1 Cache MISS");

        // L2 Cache
        if (L2.containsKey(videoId)) {
            L2Hits++;
            System.out.println("L2 Cache HIT (5ms)");

            VideoData data = L2.get(videoId);

            // Promote to L1
            L1.put(videoId, data);
            System.out.println("Promoted to L1");

            return data;
        }

        System.out.println("L2 Cache MISS");

        // L3 Database
        if (database.containsKey(videoId)) {
            L3Hits++;
            System.out.println("L3 Database HIT (150ms)");

            VideoData data = database.get(videoId);

            // Add to L2
            L2.put(videoId, data);

            return data;
        }

        System.out.println("Video not found");
        return null;
    }

    // Cache invalidation
    public void invalidateVideo(String videoId) {
        L1.remove(videoId);
        L2.remove(videoId);
        database.remove(videoId);
        System.out.println("Video " + videoId + " invalidated from cache.");
    }

    // Cache statistics
    public void getStatistics() {

        int total = L1Hits + L2Hits + L3Hits;

        System.out.println("\nCache Statistics:");

        if (total == 0) total = 1;

        System.out.println("L1 Hit Rate: " + (L1Hits * 100.0 / total) + "%");
        System.out.println("L2 Hit Rate: " + (L2Hits * 100.0 / total) + "%");
        System.out.println("L3 Hit Rate: " + (L3Hits * 100.0 / total) + "%");

        System.out.println("Overall Requests: " + total);
    }
}

public class CacheDemo {

    public static void main(String[] args) {

        MultiLevelCache cache = new MultiLevelCache();

        // Add videos to database
        cache.addVideoToDatabase("video_123", "Movie Data 123");
        cache.addVideoToDatabase("video_999", "Movie Data 999");

        System.out.println("Request 1:");
        cache.getVideo("video_123");

        System.out.println("\nRequest 2:");
        cache.getVideo("video_123");

        System.out.println("\nRequest 3:");
        cache.getVideo("video_999");

        cache.getStatistics();

        // Cache invalidation example
        cache.invalidateVideo("video_123");
    }
}