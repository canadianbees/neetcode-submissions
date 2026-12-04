class Solution {
    public int longestOnes(int[] nums, int k) {

      int zero_count = 0;
      int left_ptr = 0;


      for(int right_ptr = 0; right_ptr < nums.length; right_ptr++){

        if(nums[right_ptr] == 0){
            zero_count++;
        }

        if(zero_count > k){

            if(nums[left_ptr] == 0){
                zero_count--;
            }

            left_ptr += 1;

        }


      }  


        return nums.length - left_ptr;
    }
}