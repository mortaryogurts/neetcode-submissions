class Solution {
    public boolean checkValidString(String s) {
        if (s.charAt(0) == ')') return false;

        int leftMin = 0;
        int leftMax = 0;
        for (int i = 0; i < s.length(); i++){
            if (s.charAt(i) == '('){
                leftMin+=1;
                leftMax+=1;
            }else if(s.charAt(i) == ')'){
                leftMin-=1;
                leftMax-=1;
            }else{
                leftMin-=1;
                leftMax+=1;
            }
            if(leftMin < 0) leftMin=0;
            if(leftMax < 0) return false;
        }

        if(leftMin==0) return true;
        else return false;
    }
}
