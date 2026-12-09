class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashMap<Integer, Integer> freq = new HashMap<>();
        for(int num : nums){
            int c = freq.getOrDefault(num, 0) + 1;
            if(c==2) return true;
            freq.put(num, c);
        }
        return false;

    }
}