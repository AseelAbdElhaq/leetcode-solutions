
import java.util.*;

class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        ArrayList<Integer> visited = new ArrayList<>();
        ArrayList<Integer> frequency = new ArrayList<>();

        // Step 1: Count frequency of each unique number
        for (int i = 0; i < nums.length; i++) {

            if (contains(visited, nums[i])) {
                continue;
            }

            int count = 0;

            for (int j = 0; j < nums.length; j++) {
                if (nums[i] == nums[j]) {
                    count++;
                }
            }

            visited.add(nums[i]);
            frequency.add(count);
        }

        // Step 2: Find the top k frequent elements
        int[] result = new int[k];

        for (int i = 0; i < k; i++) {

            int maxIndex = 0;

            for (int j = 1; j < frequency.size(); j++) {
                if (frequency.get(j) > frequency.get(maxIndex)) {
                    maxIndex = j;
                }
            }

            result[i] = visited.get(maxIndex);

            // Prevent selecting the same number again
            frequency.set(maxIndex, -1);
        }

        return result;
    }

    public boolean contains(ArrayList<Integer> v, int num) {

        for (int i = 0; i < v.size(); i++) {
            if (v.get(i) == num) {
                return true;
            }
        }

        return false;
    }
}
