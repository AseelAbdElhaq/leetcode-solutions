class Solution {
    public void moveZeroes(int[] nums) {
        int i = 0;
        int j = 1;
        while (j < nums.length) {
            int x = nums[i];
            int y = nums[j];

            if (x != 0) {          
                i++;
                j++;
            } else if (y != 0) {  
                nums[i] = y;
                nums[j] = x;
                i++;
                j++;
            } else {              
                j++;
            }
        }
    }
}