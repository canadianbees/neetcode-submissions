/*

[1,1,1,0,0,0,1,1,1,1,0], k = 2

[1,1,1,0]
zero_count = 1
left_ptr = 0
right_ptr = 3

[(1,1,1,0,0)]
zero_count = 2
left_ptr = 0
right_ptr = 4

[(1,1,1,0,0,0)]
zero_count = 3 > k
left_ptr = 0
right_ptr = 5

[1,(1,1,0,0,0)]
zero_count = 3
left_ptr = 1
right_ptr = 5

[1,1,(1,0,0,0,1)]
zero_count = 3
left_ptr = 2
right_ptr = 6

[1,1,1,(0,0,0,1,1)]
zero_count = 3
left_ptr = 3
right_ptr = 7

[1,1,1,0,(0,0,1,1,1)]
zero_count = 2
left_ptr = 4
right_ptr = 8

[1,1,1,0,(0,0,1,1,1,1)]
zero_count = 2
left_ptr = 4
right_ptr = 9

[1,1,1,0,(0,0,1,1,1,1,0)]
zero_count = 3
left_ptr = 4
right_ptr = 10

[1,1,1,0,0,(0,1,1,1,1,0)]
zero_count = 2
left_ptr = 5
right_ptr = 10

[1,1,1,0,0,0,1,1,1,1,0], k = 2
*/


class Solution {
    public int longestOnes(int[] nums, int k) {

        int zero_count = 0;
        int left_ptr = 0;

        for(int right_ptr = 0; right_ptr < nums.length; right_ptr ++){

            if(nums[right_ptr] == 0){
                zero_count +=1;
            }

            if (zero_count > k){

                if(nums[left_ptr] == 0){
                    zero_count -=1;
                }

                left_ptr += 1;
               
            }

        }

    return nums.length - left_ptr;

    }
}