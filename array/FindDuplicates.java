
import java.util.HashSet;

public class FindDuplicates {
  public static void main(String[] args) {

    int arr[] = { 1, 3, 7, 9, 4, 3, 2, 5, 78, 8, 8, 8, 5, 3, 3 };
    findDuplicates(arr);
  }

  public static void findDuplicates(int arr[]) {

    HashSet<Integer> set = new HashSet<>();
    HashSet<Integer> printed = new HashSet<>();

    for (int i = 0; i < arr.length - 1; i++) {

      if (!set.add(arr[i])) {  // if already in seen → duplicate
        printed.add(arr[i]);
      }

    }
    System.out.println(printed);
  }

  // One loop only → O(n)
}
