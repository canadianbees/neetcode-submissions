from collections import defaultdict

class Solution:
    def longestConsecutive(self, nums: List[int]) -> int:

        if not nums:
            return 0
        
        dedupe_list = set(nums)

        table = defaultdict(list)

        for num in dedupe_list:

            if num - 1 not in dedupe_list:
                target = num

                while target in dedupe_list:
                    table[num].append(target)
                    target += 1

        print(table.values())
        return max(len(seq) for seq in table.values())

    
        
        """
        [0, 0]
         n

        { 0: []
        -1: []
       }                

        { 0: [-1]
        -1: [0]
       }   

        [0,3,2,5,4,6,1,1]
            s           f
        if nums[f] == nums[s] + 1
           length += 1
           s += 1
        
        else:
            if(f == len(nums) - 1):
                f == 0

            else:
                f += 1
        
        """

