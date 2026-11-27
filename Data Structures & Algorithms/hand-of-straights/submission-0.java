class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {

        if (hand.length % groupSize != 0)
            return false;

        HashMap<Integer, Integer> map = new HashMap<>();
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();

        for (int num : hand) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        for (Integer key : map.keySet()) {
            minHeap.offer(key);
        }

        while (!minHeap.isEmpty()) {

            int min = minHeap.peek();

            for (int i = min; i < min + groupSize; i++) {

                if (!map.containsKey(i))
                    return false;

                map.put(i, map.get(i) - 1);

                if (map.get(i) == 0) {
                    if (i != minHeap.peek()) {
                        return false;
                    } else {
                        minHeap.poll();
                    }
                }
            }
        }

        return true;
    }
}