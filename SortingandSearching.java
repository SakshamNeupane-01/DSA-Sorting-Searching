```java
import java.util.*;

/* -------------------- COMMON MODELS -------------------- */

class Transaction {
    String id;
    double fee;
    String timestamp;

    Transaction(String id, double fee, String timestamp) {
        this.id = id;
        this.fee = fee;
        this.timestamp = timestamp;
    }

    public String toString() {
        return id + ":" + fee + "@" + timestamp;
    }
}

class Client {
    String name;
    int riskScore;
    double balance;

    Client(String name, int riskScore, double balance) {
        this.name = name;
        this.riskScore = riskScore;
        this.balance = balance;
    }

    public String toString() {
        return name + "(" + riskScore + ")";
    }
}

class Trade {
    String id;
    int volume;

    Trade(String id, int volume) {
        this.id = id;
        this.volume = volume;
    }

    public String toString() {
        return id + ":" + volume;
    }
}

/* =========================================================
   PROBLEM 1: TRANSACTION SORTING
   ========================================================= */

class TransactionSorting {

    // Bubble Sort (ascending fee)
    static void bubbleSort(List<Transaction> list) {
        int n = list.size();
        boolean swapped;

        for (int i = 0; i < n - 1; i++) {
            swapped = false;

            for (int j = 0; j < n - i - 1; j++) {
                if (list.get(j).fee > list.get(j + 1).fee) {
                    Collections.swap(list, j, j + 1);
                    swapped = true;
                }
            }

            if (!swapped) break;
        }
    }

    // Insertion Sort (fee + timestamp)
    static void insertionSort(List<Transaction> list) {
        for (int i = 1; i < list.size(); i++) {
            Transaction key = list.get(i);
            int j = i - 1;

            while (j >= 0 &&
                    (list.get(j).fee > key.fee ||
                     (list.get(j).fee == key.fee &&
                      list.get(j).timestamp.compareTo(key.timestamp) > 0))) {

                list.set(j + 1, list.get(j));
                j--;
            }

            list.set(j + 1, key);
        }
    }

    static void printHighFee(List<Transaction> list) {
        for (Transaction t : list) {
            if (t.fee > 50) {
                System.out.println("Outlier: " + t);
            }
        }
    }
}

/* =========================================================
   PROBLEM 2: CLIENT RISK SORTING
   ========================================================= */

class ClientSorting {

    // Bubble Sort Ascending
    static void bubbleSort(Client[] arr) {
        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j].riskScore > arr[j + 1].riskScore) {
                    Client temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    // Insertion Sort Descending + Balance
    static void insertionSort(Client[] arr) {
        for (int i = 1; i < arr.length; i++) {
            Client key = arr[i];
            int j = i - 1;

            while (j >= 0 &&
                    (arr[j].riskScore < key.riskScore ||
                     (arr[j].riskScore == key.riskScore &&
                      arr[j].balance < key.balance))) {

                arr[j + 1] = arr[j];
                j--;
            }

            arr[j + 1] = key;
        }
    }

    static void top10(Client[] arr) {
        for (int i = 0; i < Math.min(10, arr.length); i++) {
            System.out.println(arr[i]);
        }
    }
}

/* =========================================================
   PROBLEM 3: TRADE VOLUME SORTING
   ========================================================= */

class TradeSorting {

    // Merge Sort
    static void mergeSort(Trade[] arr, int l, int r) {
        if (l < r) {
            int m = (l + r) / 2;
            mergeSort(arr, l, m);
            mergeSort(arr, m + 1, r);
            merge(arr, l, m, r);
        }
    }

    static void merge(Trade[] arr, int l, int m, int r) {
        Trade[] temp = new Trade[r - l + 1];
        int i = l, j = m + 1, k = 0;

        while (i <= m && j <= r) {
            if (arr[i].volume <= arr[j].volume)
                temp[k++] = arr[i++];
            else
                temp[k++] = arr[j++];
        }

        while (i <= m) temp[k++] = arr[i++];
        while (j <= r) temp[k++] = arr[j++];

        for (int x = 0; x < temp.length; x++)
            arr[l + x] = temp[x];
    }

    // Quick Sort (Descending)
    static void quickSort(Trade[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    static int partition(Trade[] arr, int low, int high) {
        int pivot = arr[high].volume;
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (arr[j].volume > pivot) {
                i++;
                Trade temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        Trade temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        return i + 1;
    }

    static int totalVolume(Trade[] arr) {
        int sum = 0;
        for (Trade t : arr) sum += t.volume;
        return sum;
    }
}

/* =========================================================
   PROBLEM 5 & 6: SEARCHING
   ========================================================= */

class Searching {

    // Linear Search
    static int linearSearch(String[] arr, String target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].equals(target)) return i;
        }
        return -1;
    }

    // Binary Search
    static int binarySearch(String[] arr, String target) {
        int low = 0, high = arr.length - 1;

        while (low <= high) {
            int mid = (low + high) / 2;

            if (arr[mid].equals(target)) return mid;
            else if (arr[mid].compareTo(target) < 0) low = mid + 1;
            else high = mid - 1;
        }
        return -1;
    }

    // Floor & Ceiling
    static int floor(int[] arr, int target) {
        int res = -1;
        for (int num : arr) {
            if (num <= target) res = num;
        }
        return res;
    }

    static int ceiling(int[] arr, int target) {
        for (int num : arr) {
            if (num >= target) return num;
        }
        return -1;
    }
}

/* =========================================================
   MAIN DRIVER
   ========================================================= */

public class Main {
    public static void main(String[] args) {

        // Problem 1 Demo
        List<Transaction> transactions = new ArrayList<>();
        transactions.add(new Transaction("id1", 10.5, "10:00"));
        transactions.add(new Transaction("id2", 25.0, "09:30"));
        transactions.add(new Transaction("id3", 5.0, "10:15"));

        TransactionSorting.bubbleSort(transactions);
        System.out.println("Bubble Sorted: " + transactions);

        TransactionSorting.insertionSort(transactions);
        System.out.println("Insertion Sorted: " + transactions);

        TransactionSorting.printHighFee(transactions);

        // Problem 2 Demo
        Client[] clients = {
                new Client("C", 80, 1000),
                new Client("A", 20, 500),
                new Client("B", 50, 800)
        };

        ClientSorting.bubbleSort(clients);
        System.out.println("Clients Asc: " + Arrays.toString(clients));

        ClientSorting.insertionSort(clients);
        System.out.println("Clients Desc: " + Arrays.toString(clients));

        ClientSorting.top10(clients);

        // Problem 3 Demo
        Trade[] trades = {
                new Trade("t1", 100),
                new Trade("t2", 300),
                new Trade("t3", 500)
        };

        TradeSorting.mergeSort(trades, 0, trades.length - 1);
        System.out.println("Merge Sorted: " + Arrays.toString(trades));

        TradeSorting.quickSort(trades, 0, trades.length - 1);
        System.out.println("Quick Sorted Desc: " + Arrays.toString(trades));

        System.out.println("Total Volume: " + TradeSorting.totalVolume(trades));

        // Problem 5 & 6 Demo
        String[] logs = {"accA", "accB", "accB", "accC"};
        System.out.println("Linear: " + Searching.linearSearch(logs, "accB"));
        System.out.println("Binary: " + Searching.binarySearch(logs, "accB"));

        int[] risks = {10, 25, 50, 100};
        System.out.println("Floor(30): " + Searching.floor(risks, 30));
        System.out.println("Ceiling(30): " + Searching.ceiling(risks, 30));
    }
}

