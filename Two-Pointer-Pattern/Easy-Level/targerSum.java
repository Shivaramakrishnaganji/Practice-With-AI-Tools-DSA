import java.util.*;

public class targerSum {

    static boolean UsingHasing(int arr[], int target) {

        HashSet<Integer> seen = new HashSet<>();
        for (int num : arr) {
            int compliment = (target - num);
            if (seen.contains(compliment)) {
                return true;
            }
        }
        return false;

    }

    static boolean targetSum(int arr[], int target) {
        int left = 0, right = arr.length - 1;
        int sum;
        while (left <= right) {
            sum = arr[left] + arr[right];
            if (sum == target) {
                return true;
            }
            if (sum < target) {
                left++;
            } else {
                right--;
            }
        }
        return false;
    }

    public static void main(String args[]) {

        int[] arr = { 1, 3, 4, 5, 7, 10, 11 };

        int target = 9;
        System.out.print(targetSum(arr, target));
    }
}