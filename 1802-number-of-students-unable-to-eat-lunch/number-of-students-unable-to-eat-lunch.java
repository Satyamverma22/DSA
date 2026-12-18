class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
        int n = sandwiches.length;
        Stack<Integer> st = new Stack<>();

        for(int i = n-1;i >= 0;i--){
            st.push(sandwiches[i]);
        }

        int count0 = 0;
        int count1 = 0;
        for(int i = 0;i < students.length;i++){
            if(students[i] == 0) count0++;
            else count1++;
        }

        while(!st.isEmpty()){
            if(st.peek() == 0 && count0 > 0){
                count0--;
                st.pop();
            }
            else if(st.peek() == 1 && count1 > 0){
                count1--;
                st.pop();
            }else break;
        }
        return st.size();
    }
}