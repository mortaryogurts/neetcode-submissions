class Solution {
    public boolean isValid(String s) {
        if (s.length() == 1)
            return false;
        Stack<Character> stk = new Stack<>();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (s.charAt(i) == '(' || s.charAt(i) == '[' || s.charAt(i) == '{') {
                stk.push(s.charAt(i));
            } else {
                if (!stk.isEmpty()) {
                    if (ch == ')' && stk.pop() != '(')
                        return false;
                    else if (ch == '}' && stk.pop() != '{')
                        return false;
                    else if (ch == ']' && stk.pop() != '[')
                        return false;
                }else return false;
            }
        }

        if(stk.isEmpty()) return true;
        else return false;
    }
}
