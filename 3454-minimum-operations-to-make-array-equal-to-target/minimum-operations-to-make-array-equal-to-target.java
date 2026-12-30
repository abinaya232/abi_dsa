class Solution {
    public long minimumOperations(int[] nums, int[] target) {
        long ans=0;
        long prev=0;
        for(int i=0;i<nums.length;i++){
            long curr=(long)target[i]-nums[i];
            ans+=Math.abs(curr-prev);
            prev=curr;
        }
        ans+=Math.abs(prev);
        return ans/2;
    }
}