class Solution {
    public int jump(int[] nums) {
        int currEnd = 0;
        int farthest = 0;
        int jumps = 0;
        
        for(int i=0; i<nums.length-1; i++){
            farthest = Math.max(farthest, nums[i] + i);
            if(currEnd == i){
                jumps++;
                currEnd = farthest;


                if(currEnd >= nums.length - 1){
                    break;
                }
            }
        }

        return jumps;
    }
}
