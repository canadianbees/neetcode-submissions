class Solution:
    def longestConsecutive(self, nums: List[int]) -> int:

        """
        [2,20,4,10,3,4,5]
        set() for dedupe
        max_l = 0
        length = 0

        for num in nums:

            if num - 1 in list:
                skip

            target  = num
            length = 1
            while target in list:
                
                target += 1
                length += 1

            max_l = max(max_l, length)

        return max_l
        """

        unique_nums = set(nums)
        longest = 0

        for num in unique_nums:

            if num - 1 in unique_nums:
                continue

            target = num
            curr_len = 0

            while target in unique_nums:
                curr_len += 1
                target += 1
                

            longest = max(curr_len, longest)

        return longest
        