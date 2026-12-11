class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> st = new Stack<>();

        for(int i = 0;i < tokens.length;i++){
            String ch = tokens[i];

            if(ch.equals("+") || ch.equals("*") || 
                ch.equals("-") || ch.equals("/")){
                    int b = st.pop();
                    int a = st.pop();
                    int result = 0;

                    if(ch.equals("+")){
                        result = a + b;
                        st.push(result);
                    }else if(ch.equals("-")){
                        result = a - b;
                        st.push(result);
                    }else if(ch.equals("*")){
                        result = a * b;
                        st.push(result);
                    }else{
                        result = a / b;
                        st.push(result);
                    }
            }else{
                st.push(Integer.parseInt(ch));
            }
        }
        return st.pop();
    }
}