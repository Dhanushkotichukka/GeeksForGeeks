class Solution:
    def isPowerofTwo(self, n):
        return (n&(n-1) == 0)