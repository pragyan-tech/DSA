class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        int ans=0;
        long sum=0;
        long left=0;
        long min=Long.MAX_VALUE;
        for(int num : nums){
            sum+=num;
        }
        for(int i=0;i<n;i++){
            left+= nums[i];
            long leftavg= left / (i+1);
            long rightavg= (sum - left) / Math.max(n-i-1, 1);
            long diff= Math.abs(leftavg - rightavg);

            if(diff < min){
                min=diff;
                ans=i;
            }
        }
        return ans;
    }
}