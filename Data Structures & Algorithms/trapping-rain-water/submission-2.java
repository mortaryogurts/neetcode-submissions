class Solution {
    public int trap(int[] height) {
        if (height.length == 1 || height.length == 2)
            return 0;
        int i = 0;

        while (i < height.length && height[i] == 0) {
            i++;
        }
        if (i == height.length - 1)
            return 0;
        int trapped = 0;
        int j;
        while (i < height.length - 1) {
            List<Integer> lst = new ArrayList<>();
            j = i + 1;
            while (j < height.length && height[i] > height[j]) {
                lst.add(height[j]);
                j++;
            }
            if (j < height.length) {
                for (int h : lst) {
                    int heightDiff = height[i] - h;
                    trapped += heightDiff;
                }
                i = j;
            }else{
                int maxIndex = i + 1;

                for (int k = i + 1; k < height.length; k++) {
                    if (height[k] > height[maxIndex]) {
                        maxIndex = k;
                    }
                }

                for (int k = i + 1; k < maxIndex; k++) {
                    trapped += height[maxIndex] - height[k];
                }

                i = maxIndex;
            }

        }
        return trapped;
    }
}
