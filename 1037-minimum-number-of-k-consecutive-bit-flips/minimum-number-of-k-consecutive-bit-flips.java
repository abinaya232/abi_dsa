class Solution {
    public int minKBitFlips(int[] nums, int k) {
        Queue<Integer> q = new LinkedList<>();
        int count=0;
        int n=nums.length;
        for(int i=0;i<n;i++){
            if(!q.isEmpty()&&q.peek()+k<=i){
                q.poll();
            }
            if((nums[i]+q.size())%2==0){
                if(i+k > n) return -1;
                q.offer(i);
                count++;
            }
        }
        return count;
    }
}