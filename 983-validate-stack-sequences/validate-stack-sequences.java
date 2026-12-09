class Solution {
    public boolean validateStackSequences(int[] pushed, int[] popped) {
        int m = pushed.length;
        Stack<Integer> st = new Stack<>();

        int i = 0;
        int j = 0;

        while(i < m && j < m){
            st.push(pushed[i]);

            while(!st.isEmpty() && i < m && st.peek() == popped[j]){
                st.pop();
                j++;
            }
            i++;
        }
        return st.isEmpty();
    }
}