class Solution {
    public boolean isPalindrome(String s) {
        String str = s.replaceAll("\\s+", "").toLowerCase();

        int i=0;
        int j=str.length()-1;

        while(i <= j){
            while( i<j && !alphaNum(str.charAt(i))) i++;
            while( i<j && !alphaNum(str.charAt(j))) j--;
            if(str.charAt(i)!=str.charAt(j)) return false;
            i++;
            j--;
        }

        return true;


    

        

    }
    boolean alphaNum(char c){
        return (c >= 'A' && c <= 'Z' || 
        c >= 'a' && c<='z' ||
        c >= '0' && c<='9');
    }
}
