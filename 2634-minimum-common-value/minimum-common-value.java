class Solution {
    public int getCommon(int[] nums1, int[] nums2) {
        int n1=nums1.length;
        int n2=nums2.length;
        int ans[]=new int[100];
        int i=0,j=0;

        while(i<n1 && j<n2){
                if(nums1[i]==nums2[j]){
                    // ans[k++]=nums1[i];
                    return nums1[i];
                }
                else if(nums1[i]<nums2[j]) i++;
                else j++;
            
        }
        // int res=0;
        // for(int i=0;i<k;i++){
        //     res= Math.min(ans[i],res);
        // }
        // return res;
        return -1;
    }
}