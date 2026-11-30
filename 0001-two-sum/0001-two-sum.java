class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> h = new HashMap<>();
        int[] r = new int[2];
        for (int i = 0; i < nums.length; ++i) {
            int x = target - nums[i];
            if (h.containsKey(x)) {
                r[0] = h.get(x);
                r[1] = i;
                return r;
            }
            h.put(nums[i], i);
        }
        return r;
    }
}