import java.util.*;

class Client {
    String name;
    int riskScore;
    double balance;

    Client(String n, int r, double b) {
        name = n;
        riskScore = r;
        balance = b;
    }

    public String toString() {
        return name + ":" + riskScore;
    }
}

public class Problem2ClientRisk {

    static void bubbleSort(Client[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - i - 1; j++) {
                if (arr[j].riskScore > arr[j + 1].riskScore) {
                    Client temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
        System.out.println("Bubble: " + Arrays.toString(arr));
    }

    static void insertionSort(Client[] arr) {
        for (int i = 1; i < arr.length; i++) {
            Client key = arr[i];
            int j = i - 1;

            while (j >= 0 && arr[j].riskScore < key.riskScore) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
        System.out.println("Insertion DESC: " + Arrays.toString(arr));
    }

    public static void main(String[] args) {
        Client[] arr = {
                new Client("C", 80, 1000),
                new Client("A", 20, 500),
                new Client("B", 50, 800)
        };

        bubbleSort(arr.clone());
        insertionSort(arr);

        System.out.println("Top risks:");
        for (int i = 0; i < Math.min(3, arr.length); i++) {
            System.out.println(arr[i]);
        }
    }
}