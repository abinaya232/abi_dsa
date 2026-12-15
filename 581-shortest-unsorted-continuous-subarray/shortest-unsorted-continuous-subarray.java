class Solution {
    public int findUnsortedSubarray(int[] nums) {
        int n=nums.length;
        int arr[]=nums.clone();
        Arrays.sort(arr);
        int first=-1,last=-1;
        for(int i=0;i<n;i++){
            if(nums[i]!=arr[i]){
                if(first==-1){
                    first=i;
                }
                last=i;
            }
        }
        if(first==-1){
            return 0;
        }
        return last-first+1;
    }
}