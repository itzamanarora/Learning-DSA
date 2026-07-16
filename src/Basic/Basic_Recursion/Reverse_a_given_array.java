package Basic.Basic_Recursion;

public class Reverse_a_given_array {
    public static void main(String[] args) {
        int[] arr = {5, 4, 3, 2, 1};

        reverseAnArray(arr, 0, arr.length - 1);
        for (int num : arr) {
            System.out.print(num);
        }
    }

    public static void reverseAnArray(int[] arr, int left, int right) {

        if (left >= right)
            return;

        int temp = arr[left];
        arr[left] = arr[right];
        arr[right] = temp;

        reverseAnArray(arr, left + 1, right - 1);
    }
}

