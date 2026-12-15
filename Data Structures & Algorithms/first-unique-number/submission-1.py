from collections import defaultdict
class FirstUnique:

    def __init__(self, nums: List[int]):
        self.freq = defaultdict(int)
        for num in nums:
            self.freq[num] += 1
        self.unique = OrderedDict({v: 1 for v in nums if self.freq[v] == 1})

    def showFirstUnique(self) -> int:
        if not self.unique:
            return -1

        else:
           return next(v for v in self.unique.keys())


    def add(self, value: int) -> None:
        self.freq[value] += 1

        if self.freq[value] == 1:
            self.unique[value] = 1

        elif value in self.unique:
            self.unique.pop(value)


        


# Your FirstUnique object will be instantiated and called as such:
# obj = FirstUnique(nums)
# param_1 = obj.showFirstUnique()
# obj.add(value)
