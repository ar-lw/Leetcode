class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int ans=0;
        int max=0;
       for(int i=0;i<k;i++){
            ans+=nums[i];
       }
       max=ans;
       for(int i=k;i<nums.length;i++){
            ans=ans-nums[i-k]+nums[i];
            max=Math.max(max,ans);


       }
       return (max*1.0/k);
    }
}