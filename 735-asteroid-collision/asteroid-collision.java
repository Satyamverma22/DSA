class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> st = new Stack<>();

        for(int i = 0;i < asteroids.length;i++){

            while(!st.isEmpty() && asteroids[i] < 0 && st.peek() > 0){
                int sum = asteroids[i] + st.peek();
                if(sum < 0){
                    st.pop();
                }else if(sum > 0){
                    asteroids[i] = 0;
                }else{
                    st.pop();
                    asteroids[i] = 0;
                }
            }
            if(asteroids[i] != 0){
                st.push(asteroids[i]);
            }
        }

        int n = st.size();
        int[] arr = new int[n];
        int i = n-1;
        while(!st.isEmpty()){
            arr[i] = st.pop();
            i--;
        }
        return arr;
    }
}