class Solution {
    public int[] productExceptSelf(int[] nums) {
        int [] left = new int [nums.length];
        int [] right = new int [nums.length];
        int [] answer = new int [nums.length];
        left[0]=1;
        right[nums.length-1]=1;

        for (int i = 1 ; i < nums.length ; ++i){
            left[i]=nums[i-1]*left[i-1];
        }
        for (int j = nums.length-2 ; j >= 0 ; --j){
            right[j]=nums[j+1]*right[j+1];
        }
        for (int r = 0 ; r<nums.length ; ++r){
            answer[r]=left[r]*right[r];
        }
        return answer ;
    }
}