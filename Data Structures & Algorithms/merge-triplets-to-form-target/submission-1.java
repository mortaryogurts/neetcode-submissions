class Solution {
    public boolean mergeTriplets(int[][] triplets, int[] target) {
        boolean first = false;
        boolean second = false;
        boolean third = false;
        int t1=target[0];
        int t2=target[1];
        int t3=target[2];
        for(int i=0; i < triplets.length; i++){

            int f = triplets[i][0];
            int s = triplets[i][1];
            int t = triplets[i][2];
            if(f > t1|| 
            s > t2 || 
            t > t3) {

                continue;
            }
            else{
                if(f == t1) first=true;
                if(s == t2) second=true;
                if(t==t3) third=true; 
            }
        }

        return first && second && third;
    }
}
