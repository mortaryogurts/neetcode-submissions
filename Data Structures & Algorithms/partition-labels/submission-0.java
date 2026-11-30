class Solution {
    public List<Integer> partitionLabels(String s) {
        List<Integer> ans = new ArrayList<>();
        HashMap<Character, Integer> limit = new HashMap<>();
        for (int i=0; i<s.length(); i++){
            limit.put(s.charAt(i), i);
        }
        int size = 0;
        int maxLimit = 0;
        for(int i=0; i<s.length(); i++){
            
            maxLimit = Math.max(maxLimit, limit.get(s.charAt(i)));
            size++;

            if(maxLimit == i){
                ans.add(size);
                size = 0;
                continue;

            }
        }  
        return ans;
    }
}
