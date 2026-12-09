class Solution {
    public boolean backspaceCompare(String s, String t) {
        Stack<Character> st = new Stack<>();

        StringBuilder val1 = new StringBuilder();
        StringBuilder val2 = new StringBuilder();

        for(int i = 0;i < s.length();i++){
            if(s.charAt(i) == '#'){
                if(!st.isEmpty()){
                    st.pop();
                }
            }else{
                st.push(s.charAt(i));
            }
        }
        while(st.size() > 0){
            val1.append(st.pop());
        }

        for(int i = 0;i < t.length();i++){
            if(t.charAt(i) == '#'){
                if(!st.isEmpty()){
                    st.pop();
                };
            }else{
                st.push(t.charAt(i));
            }
        }
        while(st.size() > 0){
            val2.append(st.pop());
        }
        
        return val1.toString().equals(val2.toString());
    }
}