class Solution {
    public int calPoints(String[] operations) {
        int score = 0;
        Stack<Integer> st = new Stack<>();

        for(int i = 0;i < operations.length;i++){
            String number = operations[i];

            if(number.equals("+")){
                int val1 = st.pop();
                int val2 = st.pop();
                int newsum = val1 + val2;
                st.push(val2);
                st.push(val1);
                st.push(newsum);
            }else if(number.equals("C")){
                st.pop();
            }else if(number.equals("D")){
                st.push(st.peek() * 2);
            }else{
                st.push(Integer.parseInt(number));
            }
        }

        while(st.size() > 0){
            score += st.pop();
        }

        return score;
    }
}