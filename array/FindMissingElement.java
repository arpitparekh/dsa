
public class FindMissingElement {
  public static void main(String[] args) {

    int arr[] = { 1, 2, 3, 4, 5, 6, 7, 8, 10 };

    findMissing(arr);

  }

  public static void findMissing(int arr[]) {

    int low = arr[0];
    int high = arr[arr.length - 1];

    int expectedSum = (low + high) * (high - low + 1) / 2;  // formula for sum of n natural numbers
    int actualSum = 0;

    for (int num : arr) {
      actualSum += num;
    }
    int missingByFormula = expectedSum - actualSum;
    System.out.println("Missing Number is: " + missingByFormula);
  }
}
