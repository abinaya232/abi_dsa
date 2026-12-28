class Solution {
    public int longestSubarray(int[] nums, int limit) {
        Deque<Integer> maxdq= new ArrayDeque<>();
        Deque<Integer> mindq= new ArrayDeque<>();

        int left=0,ans=0;
        for(int right=0;right<nums.length;right++){
            while(!maxdq.isEmpty() && nums[maxdq.peekLast()]<nums[right]){
                maxdq.pollLast();
            }
            maxdq.offerLast(right);
             while(!mindq.isEmpty() && nums[mindq.peekLast()]>nums[right]){
                mindq.pollLast();
            }
            mindq.offerLast(right);

            while(nums[maxdq.peekFirst()]-nums[mindq.peekFirst() ]>limit){
                if(maxdq.peekFirst()==left){
                    maxdq.pollFirst();
                }
                if(mindq.peekFirst()==left){
                    mindq.pollFirst();
                }
                left++;
            }
        
            ans=Math.max(ans,right-left+1);
        }
        return ans;
    }
}