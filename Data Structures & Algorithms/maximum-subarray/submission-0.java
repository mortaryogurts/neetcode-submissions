class Solution {
    public int maxSubArray(int[] nums) {
        
        int ans = Integer.MIN_VALUE;
        int n = nums.length;
        int currSum = 0;

        for(int i = 0; i < n; i++){
            currSum+=nums[i];
            ans = Math.max(ans, currSum);

            if(currSum < 0){
                currSum = 0;
            }
        }

        return ans;
    }
}
