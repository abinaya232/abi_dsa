class Solution {
    public int largestSumAfterKNegations(int[] nums, int k) {
        Arrays.sort(nums);
        int n=nums.length;
        int sum=0;
        int minn=Integer.MAX_VALUE;
        for(int i=0;i<n;i++){
            if(nums[i]<0&& k>0){
                nums[i]=-nums[i];
                k--;
            }
        }
        for(int i=0;i<n;i++){
            sum+=nums[i];
            minn=Math.min(minn,nums[i]);
        }
        if(k%2==1){
            sum=sum-2*minn;
        }
        return sum;
    }
}