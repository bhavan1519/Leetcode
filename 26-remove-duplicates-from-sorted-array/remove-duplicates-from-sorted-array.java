class Solution {
    public int removeDuplicates(int[] nums) {
        int[] arr = new int[nums.length];
        int j=0,i=0;
        for(i=1;i<nums.length;i++){
            if(nums[i-1]!=nums[i]){
                arr[j]=nums[i-1];
                j++;
            }
        }
        nums[j]=nums[i-1];
        for(int l=0;l<j;l++){
            nums[l]=arr[l];
        }
        return j+1;
    }
}