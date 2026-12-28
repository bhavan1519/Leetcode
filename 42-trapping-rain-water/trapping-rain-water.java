class Solution {
    public int trap(int[] height) {
        int left=0,right=height.length-1;
        int lm=0,rm=0,water=0;
        while(left<right){
            if(height[left]<=height[right]){
                lm = Math.max(lm,height[left]);
                water+= lm-height[left];
                left++;
            }else{
                rm = Math.max(rm,height[right]);
                water+= rm-height[right];
                right--;
            }
        }
        return water;
    }
}