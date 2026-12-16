class Solution {
    public int[] nextGreaterElements(int[] nums) {

        int n = nums.length;
        int[] ans = new int[n];
        Arrays.fill(ans, -1);

        Stack<Integer> stack = new Stack<>();

        for(int i = 2*n-1;i >= 0;i--){
            while(stack.size() > 0 && nums[stack.peek()] <= nums[i%n]){
                stack.pop();
            };

            if(i < n){
                ans[i%n] = stack.isEmpty() ? -1 : nums[stack.peek()];
            }
            stack.push(i%n);
        }
        return ans;
    }
}