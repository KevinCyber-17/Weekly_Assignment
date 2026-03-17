import java.util.*;

class Transaction {
    int id;
    int amount;
    String merchant;
    String account;
    int time; // minutes from start of day

    public Transaction(int id, int amount, String merchant, String account, int time) {
        this.id = id;
        this.amount = amount;
        this.merchant = merchant;
        this.account = account;
        this.time = time;
    }
}

class FraudDetectionSystem {

    List<Transaction> transactions;

    public FraudDetectionSystem(List<Transaction> transactions) {
        this.transactions = transactions;
    }

    // 1️⃣ Classic Two Sum
    public void findTwoSum(int target) {

        Map<Integer, Transaction> map = new HashMap<>();

        for (Transaction t : transactions) {

            int complement = target - t.amount;

            if (map.containsKey(complement)) {
                Transaction other = map.get(complement);

                System.out.println("TwoSum Pair: (" + other.id + ", " + t.id + ")");
            }

            map.put(t.amount, t);
        }
    }

    // 2️⃣ Two Sum within 1 hour window
    public void findTwoSumWithinTime(int target) {

        Map<Integer, Transaction> map = new HashMap<>();

        for (Transaction t : transactions) {

            int complement = target - t.amount;

            if (map.containsKey(complement)) {

                Transaction other = map.get(complement);

                if (Math.abs(t.time - other.time) <= 60) {
                    System.out.println("TwoSum within 1hr: (" + other.id + ", " + t.id + ")");
                }
            }

            map.put(t.amount, t);
        }
    }

    // 3️⃣ K-Sum (recursive)
    public void findKSum(int k, int target) {

        List<Integer> current = new ArrayList<>();
        kSumHelper(0, k, target, current);
    }

    private void kSumHelper(int index, int k, int target, List<Integer> current) {

        if (k == 0 && target == 0) {
            System.out.println("K-Sum Match: " + current);
            return;
        }

        if (k == 0 || index >= transactions.size())
            return;

        for (int i = index; i < transactions.size(); i++) {

            current.add(transactions.get(i).id);

            kSumHelper(i + 1,
                    k - 1,
                    target - transactions.get(i).amount,
                    current);

            current.remove(current.size() - 1);
        }
    }

    // 4️⃣ Duplicate Detection
    public void detectDuplicates() {

        Map<String, List<Transaction>> map = new HashMap<>();

        for (Transaction t : transactions) {

            String key = t.amount + "-" + t.merchant;

            map.putIfAbsent(key, new ArrayList<>());
            map.get(key).add(t);
        }

        for (String key : map.keySet()) {

            List<Transaction> list = map.get(key);

            if (list.size() > 1) {

                System.out.print("Duplicate transactions → Amount: "
                        + list.get(0).amount + ", Merchant: "
                        + list.get(0).merchant + " Accounts: ");

                for (Transaction t : list) {
                    System.out.print(t.account + " ");
                }

                System.out.println();
            }
        }
    }
}

public class TransactionDemo {

    public static void main(String[] args) {

        List<Transaction> transactions = new ArrayList<>();

        transactions.add(new Transaction(1, 500, "Store A", "acc1", 600));
        transactions.add(new Transaction(2, 300, "Store B", "acc2", 615));
        transactions.add(new Transaction(3, 200, "Store C", "acc3", 630));
        transactions.add(new Transaction(4, 500, "Store A", "acc4", 640));

        FraudDetectionSystem system = new FraudDetectionSystem(transactions);

        System.out.println("Classic Two Sum:");
        system.findTwoSum(500);

        System.out.println("\nTwo Sum within 1 hour:");
        system.findTwoSumWithinTime(500);

        System.out.println("\nK-Sum (k=3, target=1000):");
        system.findKSum(3, 1000);

        System.out.println("\nDuplicate Detection:");
        system.detectDuplicates();
    }
}