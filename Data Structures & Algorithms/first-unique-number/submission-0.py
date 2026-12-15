from collections import defaultdict
class FirstUnique:

    def __init__(self, nums: List[int]):
        self.freq = defaultdict(int)
        for num in nums:
            self.freq[num] += 1

    def showFirstUnique(self) -> int:
        for key, value in self.freq.items():
            if value == 1:
                return key

        return -1

    def add(self, value: int) -> None:
         self.freq[value] += 1
        


# Your FirstUnique object will be instantiated and called as such:
# obj = FirstUnique(nums)
# param_1 = obj.showFirstUnique()
# obj.add(value)
