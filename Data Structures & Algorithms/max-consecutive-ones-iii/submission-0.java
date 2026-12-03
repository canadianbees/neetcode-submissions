class Solution {
    public int longestOnes(int[] nums, int k) {

        int zero_count = 0;
        int left_ptr = 0;

        for(int index = 0; index < nums.length; index ++){
            zero_count += nums[index] ^ 1;


            if (zero_count > k){
                zero_count -= nums[left_ptr] ^ 1;
                left_ptr += 1;
            }

        }

    return nums.length - left_ptr;

    }
}