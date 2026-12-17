class Solution:
    def checkSubarraySum(self, nums: List[int], k: int) -> bool:

        curr_sum = 0
        prev_remainder = 0
        seen = set()


        for num in nums:

            curr_sum += num
            remainder = curr_sum % k

            if remainder in seen:
                return True

            seen.add(prev_remainder)
            prev_remainder = remainder
            
        return False