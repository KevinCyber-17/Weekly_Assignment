import java.util.*;

class TrieNode {
    Map<Character, TrieNode> children;
    Map<String, Integer> queryFrequency;

    public TrieNode() {
        children = new HashMap<>();
        queryFrequency = new HashMap<>();
    }
}

class AutocompleteSystem {

    private TrieNode root;
    private Map<String, Integer> globalFrequency;

    public AutocompleteSystem() {
        root = new TrieNode();
        globalFrequency = new HashMap<>();
    }

    // Insert query into Trie
    public void insertQuery(String query) {

        globalFrequency.put(query, globalFrequency.getOrDefault(query, 0) + 1);

        TrieNode node = root;

        for (char c : query.toCharArray()) {

            node.children.putIfAbsent(c, new TrieNode());
            node = node.children.get(c);

            node.queryFrequency.put(query, globalFrequency.get(query));
        }
    }

    // Return top 10 suggestions for prefix
    public List<String> search(String prefix) {

        TrieNode node = root;

        for (char c : prefix.toCharArray()) {

            if (!node.children.containsKey(c))
                return new ArrayList<>();

            node = node.children.get(c);
        }

        PriorityQueue<Map.Entry<String, Integer>> minHeap =
                new PriorityQueue<>(Comparator.comparingInt(Map.Entry::getValue));

        for (Map.Entry<String, Integer> entry : node.queryFrequency.entrySet()) {

            minHeap.offer(entry);

            if (minHeap.size() > 10)
                minHeap.poll();
        }

        List<String> result = new ArrayList<>();

        while (!minHeap.isEmpty()) {
            result.add(minHeap.poll().getKey());
        }

        Collections.reverse(result);
        return result;
    }

    // Update frequency when a search occurs
    public void updateFrequency(String query) {
        insertQuery(query);
    }
}

public class AutocompleteDemo {

    public static void main(String[] args) {

        AutocompleteSystem system = new AutocompleteSystem();

        // Initial dataset
        system.insertQuery("java tutorial");
        system.insertQuery("javascript");
        system.insertQuery("java download");
        system.insertQuery("java tutorial");
        system.insertQuery("java interview questions");

        // Search prefix
        List<String> suggestions = system.search("jav");

        System.out.println("Suggestions for 'jav':");

        int rank = 1;
        for (String s : suggestions) {
            System.out.println(rank + ". " + s);
            rank++;
        }

        // Update frequency (new trending search)
        system.updateFrequency("java 21 features");
        system.updateFrequency("java 21 features");
        system.updateFrequency("java 21 features");

        System.out.println("\nAfter updating frequency:");
        System.out.println(system.search("java"));
    }
}