import java.util.*;

class Solution {
    static ArrayList<Integer> subarraySum(int[] arr, int target) {

        int start = 0;
        int currentSum = 0;

        for (int end = 0; end < arr.length; end++) {

            currentSum += arr[end]; // expand window

            // shrink window if sum > target
            while (currentSum > target && start <= end) {
                currentSum -= arr[start];
                start++;
            }

            // check if sum == target
            if (currentSum == target) {
                ArrayList<Integer> result = new ArrayList<>();
                result.add(start + 1); // 1-based index
                result.add(end + 1);
                return result;
            }
        }

        // if no subarray found
        ArrayList<Integer> result = new ArrayList<>();
        result.add(-1);
        return result;
    }
}
        
