/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

class Solution {
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode temp = new ListNode(0); // create a dummy node '0' to append other nums to
        ListNode list = temp;

        while(list1 != null && list2!=null){ // loop while both have nums to compare
            if(list1.val < list2.val){ 
                temp.next = list1; // attach l1 node if smaller
                list1 = list1.next; // move to next node to compare
            }else{
                temp.next = list2; // attach  l2 node if smaller
                list2 = list2.next; // move to next node to compare
            }
            temp = temp.next; // move forward to new node 
        }

        if(list1!=null){
            temp.next = list1; // if l1 is still nonempty, append
        }else if (list2!=null){
            temp.next = list2; // or if l2 is still nonempty, append
        }
        return list.next; // return the head of the list and skip dummy
    }
}