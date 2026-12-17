class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int[] result = new int[temperatures.length];
        Stack<int[]> stk = new Stack<>();

        for (int i = 0; i < temperatures.length; i++){
            int t = temperatures[i];
            while(!stk.isEmpty() && t > stk.peek()[0]){
                int[] pair = stk.pop();
                result[pair[1]] = i - pair[1];
            }
            stk.push(new int[]{t, i});
        }

        return result;
    }
}
