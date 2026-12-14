

"""
x, y, z
[-1, -1, -1]

left = 0
right = 0
MAX = -9999999999

[z]xyzxyz

x, y, z
[-1, -1, 0]

max = 1
-------------
left = 0
right = 1
[zx]yzxyz

x, y, z
[1, -1, 0]

max = 2
-------------
left = 0
right = 2
[zxy]zxyz

x, y, z
[1, 2, 0]

max = 3
-------------
left = 0
right = 3

x, y, z
[1, 2, 0]

0 >= 0

z[xyz]xyz



x, y, z
[1, 2, 0]

max = 3


"""

class Solution:
    def lengthOfLongestSubstring(self, s: str) -> int:

        last_seen = [-1] * 128
        left = 0
        MAX_LEN = -9999999999


        for right in range(len(s)):

            curr_char = ord(s[right])

            if last_seen[curr_char] >= left:
                left = last_seen[curr_char] + 1


            last_seen[curr_char] = right

            MAX_LEN = max(MAX_LEN, right-left + 1)


        return max(MAX_LEN, 0)

            




        