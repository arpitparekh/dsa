public class FindDuplicates {
  public static void main(String[] args) {

    int arr[] = { 1, 3, 7, 9, 4, 3, 2, 5, 78, 8, 8, 8, 5, 3, 3 };
    findDuplicates(arr);
  }

  public static void findDuplicates(int arr[]) {
    int duplicates = 0;
    for (int i = 0; i < arr.length; i++) {
      for (int j = i + 1; j < arr.length; j++) {
        if (arr[i] == arr[j]) {
          System.out.println("Duplicate Element is: " + arr[i]);
        }
      }

    }


  }

}
