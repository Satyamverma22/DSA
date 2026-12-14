
class Solution {
    public String removeKdigits(String num, int k) {

        Stack<Character> st = new Stack<>();

        for (int i = 0; i < num.length(); i++) {

            char ch = num.charAt(i);

            while (!st.isEmpty() && k > 0 && st.peek() > ch) {
                st.pop();
                k--;
            }

            st.push(ch);
        }

        // Remove remaining digits
        while (k > 0) {
            st.pop();
            k--;
        }

        StringBuilder str = new StringBuilder();

        while (!st.isEmpty()) {
            str.append(st.pop());
        }

        str.reverse();

        // Remove leading zeros
        int i = 0;

        while (i < str.length() && str.charAt(i) == '0') {
            i++;
        }

        String result = str.substring(i);

        return result.isEmpty() ? "0" : result;
    }
}
