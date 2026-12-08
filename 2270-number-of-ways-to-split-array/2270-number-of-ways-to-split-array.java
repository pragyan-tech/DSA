class Solution {
    public int waysToSplitArray(int[] nums) {
        int n=nums.length;
        long sum=0;
        long left=0;
        int ans=0;

        for(int num : nums){
            sum+= num;
        }
        for(int i=0;i<n-1;i++){
            left+= nums[i];
            long right= sum - left;

            if(left >= right){
                ans++;
            }
        }
        return ans;
    }
}