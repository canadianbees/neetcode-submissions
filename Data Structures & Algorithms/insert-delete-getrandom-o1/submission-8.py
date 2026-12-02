import random 
class RandomizedSet:

    def __init__(self):
        # self.random_set = set()
        self.random_set = {}
        self.nums = []
        

    def insert(self, val: int) -> bool:

        if val in self.random_set:
            return False

        self.random_set[val] = len(self.nums)
        self.nums.append(val)
        return True
        

    def remove(self, val: int) -> bool:
        if val not in self.random_set:
            return False

        index = self.random_set[val]
        last_val = self.nums[-1]

        self.nums[index] = last_val
        self.random_set[last_val] = index

        self.nums.pop()


        del self.random_set[val]


        return True
        

    def getRandom(self) -> int:
        choice = random.randrange(0, len(self.nums))

        return self.nums[choice]

        


# Your RandomizedSet object will be instantiated and called as such:
# obj = RandomizedSet()
# param_1 = obj.insert(val)
# param_2 = obj.remove(val)
# param_3 = obj.getRandom()