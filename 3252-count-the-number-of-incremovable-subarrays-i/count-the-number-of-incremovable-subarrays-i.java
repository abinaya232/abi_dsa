class Solution {
    public int incremovableSubarrayCount(int[] nums) {
        int n = nums.length;
        int count = 0;

        // Select subarray to remove
        for(int i = 0; i < n; i++){
            for(int j = i; j < n; j++){

                int prev = -1;
                boolean valid = true;

                // Check remaining elements
                for(int k = 0; k < n; k++){

                    if(k >= i && k <= j){
                        continue;
                    }

                    if(nums[k] <= prev){
                        valid = false;
                        break;
                    }

                    prev = nums[k];
                }

                if(valid){
                    count++;
                }
            }
        }

        return count;
    }
}