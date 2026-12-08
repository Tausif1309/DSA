class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        int ans=0;
        long minimumAVG=Integer.MAX_VALUE;

        if(n==1){
            return 0;
        }

        long [] rightsum=new long[n];
        rightsum[n-1] = nums[n-1];
        for(int i=n-2;i>=0;i--){
            rightsum[i]=nums[i]+rightsum[i+1];
        }

        long leftsum=0;
        
        for(int i=0;i<n;i++){
            leftsum=leftsum+nums[i];
            long currLeftavg = leftsum / (i+1);
            
            long currRightavg = 0;
            if(i!=n-1){
                currRightavg = rightsum[i+1] / (n-i-1);
            }
            long currAvg =Math.abs(currLeftavg-currRightavg);

            if(currAvg< minimumAVG){
                minimumAVG=currAvg;
                ans=i;
            }

        }
        return ans;

    }
}