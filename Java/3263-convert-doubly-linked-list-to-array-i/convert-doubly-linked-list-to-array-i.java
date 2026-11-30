class Solution {
    public int[] toArray(Node head) {

        List<Integer> list = new ArrayList<>();

        Node curr = head;

        while(curr != null) {
            
            list.add(curr.val);
            curr = curr.next;
        }

        return list.stream()
            .mapToInt(Integer::intValue)
            .toArray();
    }
}