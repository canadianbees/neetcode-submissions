class Solution:
    def maxSubArray(self, nums: List[int]) -> int:
        # max_sum = nums[0]
        # curr_sum = nums[0]
        
        # for num in nums[1:]:
        #     curr_sum = max(num, curr_sum + num)
        #     print(curr_sum)
        #     max_sum = max(max_sum, curr_sum)

        # print(max_sum)

        # return max_sum

        min_prefix = 0
        prefix = 0
        max_sum = nums[0]
        
        for num in nums:
            prefix +=num
            max_sum = max(max_sum, prefix-min_prefix)
            min_prefix = min(prefix, min_prefix)

        return max_sum

        


