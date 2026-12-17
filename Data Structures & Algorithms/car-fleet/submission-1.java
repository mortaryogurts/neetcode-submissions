class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        double[][] pair = new double[position.length][2];
        for (int i = 0; i < pair.length; i++){
            pair[i][0] = position[i];
            pair[i][1] = (double) (target - position[i])/speed[i];
        }

        Arrays.sort(pair, (a,b) -> Double.compare(b[0], a[0]));
        int fleet = 0;
        double max_time_so_far = 0;
        for (double[] car : pair){
            if(car[1] > max_time_so_far){
                fleet+=1;
                max_time_so_far = car[1];
            }
        }

        return fleet;
    }
}
