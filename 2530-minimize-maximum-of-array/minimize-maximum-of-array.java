class Solution {
    public int minimizeArrayValue(int[] nums) {
        long sum=0;
        long maxx=0;
        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
            long avg=(sum+i)/(i+1);
           maxx=Math.max(maxx,avg);
        }
        return (int)maxx;
    }
}