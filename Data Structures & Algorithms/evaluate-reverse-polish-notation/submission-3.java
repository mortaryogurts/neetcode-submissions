class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> stk = new Stack<>();

        for (int i = 0; i < tokens.length; i++){
            char ch = tokens[i].charAt(0);
            if(isValidInRange(tokens[i])){
                stk.push(Integer.parseInt(tokens[i]));
            }
            else if(ch == '+'){
                int n1 = stk.pop();
                int n2 = stk.pop();
                int sum = n1 + n2;
                stk.push(sum);
            }else if(ch == '*'){
                int n1 = stk.pop();
                int n2 = stk.pop();
                int prod = n1 * n2;
                stk.push(prod);
            }else if(ch == '-'){
                int n1 = stk.pop();
                int n2 = stk.pop();
                int sub = n2 - n1;
                stk.push(sub);
            }else if(ch == '/'){
                int n1 = stk.pop();
                int n2 = stk.pop();
                int div = n2/n1;
                stk.push(div);
            }
        }

        return stk.pop();
    }

    static boolean isValidInRange(String input) {
    if (input == null) {
        return false;
    }
    
    try {
        // 1. Convert the string to an integer (throws an error if it's not a valid number)
        int number = Integer.parseInt(input.trim()); 
        
        // 2. Check if it falls within -200 to 200 (inclusive)
        return number >= -200 && number <= 200;
        
    } catch (NumberFormatException e) {
        // 3. Return false if the string contains letters, decimals, or is empty
        return false;
    }
}

}
