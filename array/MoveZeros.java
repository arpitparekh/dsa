public class MoveZeros {
  public static void main(String[] args) {

    int arr[] = { 12, 0, 0, 0, 45, 2, 6, 0, 2, 0, 1, 3 };

    // Move Zeroes (Array Manipulation / Two Pointers)

    for (int i : movezeros(arr)) {
      System.out.println(i);
    }

  }

  public static int[] movezeros(int arr[]) {

    int pos = 0; // pointer

    for (int i = 0; i < arr.length; i++) {
      if (arr[i] != 0) {
        arr[pos] = arr[i];
        pos++;
      }
    }

    while (pos < arr.length) {
      arr[pos] = 0;
      pos++;
    }

    return arr;
  }
}
