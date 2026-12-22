class Solution:

    def isPair(self, ch, top):

        if top == '(' and ch == ')':
            return True

        if top == '{' and ch == '}':
            return True

        if top == '[' and ch == ']':
            return True

        return False


    def isValid(self, s: str) -> bool:

        stack = []

        for ele in s:

            if ele in '({[':
                stack.append(ele)

            else:

                if not stack:
                    return False

                top = stack.pop()

                if not self.isPair(ele, top):
                    return False

        return len(stack) == 0