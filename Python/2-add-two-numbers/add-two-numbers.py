# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next


class Solution:
    def addTwoNumbers(self, l1: ListNode | None, l2: ListNode | None) -> ListNode | None:

        result = ListNode(0)
        current = result

        carry = 0

        while (l1 or l2 or carry != 0) :

            total = 0

            if l1:

                total += l1.val
                l1 = l1.next

            if l2:

                total += l2.val
                l2 = l2.next

            total += carry

            digit = total % 10
            carry = total // 10

            node = ListNode(digit)

            current.next = node
            current = current.next

        return result.next