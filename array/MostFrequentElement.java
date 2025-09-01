
import java.util.HashMap;
import java.util.Map;

public class MostFrequentElement {
  public static void main(String[] args) {

    // Find the Most Frequent Element in a List (Hashing / Frequency Count)
    // Hashing

    // List<Integer> arr = Arrays.asList(1, 3, 2, 3, 4, 2, 3, 5, 2, 2,9,9,9,9,9,9);
    int arr[] = { 1, 3, 2, 3, 4, 2, 3, 5, 2, 2,9,9,9 };
    FindMostFrequent(arr);
  }

  public static void FindMostFrequent(int[] arr) {

    HashMap<Integer, Integer> map = new HashMap<>();

    int maxFreq = 0;
    int value = -1;

    for (Integer num : arr) {
      map.put(num, map.getOrDefault(num, 0) + 1); // Hashing table creating // logic
    }

    for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
      if (entry.getValue() > maxFreq) {

        maxFreq = entry.getValue();
        value = entry.getKey();

      }
    }

    System.err.println(value + " appers " + maxFreq + " amount of time");

    /*
     * Time Complexity: O(n)
     * Space Complexity: O(n)
     */

  }
}
