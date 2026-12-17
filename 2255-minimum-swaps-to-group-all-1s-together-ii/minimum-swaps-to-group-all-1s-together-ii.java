class Solution {
    public int minSwaps(int[] nums) {
        int n=nums.length;
        int ones=0,zeroes=0;
        for(int i=0;i<n;i++){
            if(nums[i]==1) ones++;
        }
        for(int i=0;i<ones;i++){
            if(nums[i]==0) zeroes++;
        }

        int ans=zeroes;
        for(int i=ones;i<n*2;i++){
            if(nums[i%n]==0) zeroes++;
            if(nums[(i-ones)%n]==0){
                zeroes--;
            }
            ans=Math.min(ans,zeroes);
        }
return ans;
    }
}