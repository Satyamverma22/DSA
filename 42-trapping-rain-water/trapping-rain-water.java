class Solution {
    public int trap(int[] height) {
        int n = height.length;

        int left = 0;
        int right = n-1;

        int leftmost = 0;
        int rightmost = 0;

        int water = 0;
        while(left < right){
            if(height[left] <= height[right]){
                if(height[left] > leftmost){
                    leftmost = height[left];
                }

                water += leftmost - height[left];
                left++;
            }else{
                if(height[right] > rightmost){
                    rightmost = height[right];
                }

                water += rightmost - height[right];
                right--;
            }
        }
        return water;
    }
}