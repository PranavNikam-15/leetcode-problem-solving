class Solution:
    def reverse(self, x: int) -> int:

        n = 1

        if x < 0 :
            n = -1
            x = abs(x)

        res = 0

        while x != 0 :

            digit = x % 10

            if res > (2**31 - 1 - digit) // 10 :
                return 0

            res = res * 10 + digit
            x = x // 10

        res = res * n

        return res