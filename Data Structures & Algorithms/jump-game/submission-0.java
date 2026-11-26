class Solution {
    public boolean canJump(int[] nums) {
        if(nums.length == 1) return true;
        if(nums.length!=1 && nums[0]==0) return false;
        int n = nums.length;
        int goal = n - 1;
        int i = n - 2;
        while(i >= 0){
            if(i + nums[i] >= goal) goal = i;
            i--;
        }

        if(goal == 0) return true;
        return false;
    }
}
