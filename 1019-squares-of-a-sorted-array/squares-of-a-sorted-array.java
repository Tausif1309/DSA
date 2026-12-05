class Solution {
    public int[] sortedSquares(int[] nums) {
        int [] ans=new int[nums.length];
        int left=0;
        int right=nums.length-1;
        int pointer=ans.length-1;
        while(left<=right){
            if(Math.abs(nums[left])>= Math.abs(nums[right])){
                ans[pointer]=nums[left]*nums[left];
                left++;
                pointer--;
            }
            else {
                ans[pointer]=nums[right]*nums[right];
                right--;
                pointer--;
            }
            
        } 
        return ans;
    }
}