class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int i = 0;
        int j = numbers.length-1;
        int[] result = new int[2];
        while(i<=j){
            int n1 = numbers[i];
            int n2 = numbers[j];

            if(n1+n2 > target) j--;
            else if (n1+n2 < target) i++;
            else{
                result[0] = i+1;
                result[1] = j+1;
                break;
            }
        }

        return result;
    }
}
