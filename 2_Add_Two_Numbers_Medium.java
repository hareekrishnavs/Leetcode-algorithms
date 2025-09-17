class Solution {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) 
    {
        ListNode temp = new ListNode();
        ListNode ans = temp;

        int carryOver = 0;

        while(l1 != null || l2 != null || carryOver != 0)
        {
            int val = 0;
            int digit=0;
            if(l1 !=null)
            {
                val += l1.val;
                l1=l1.next;
            }

            if(l2 !=null)
            {
                val += l2.val;
                l2=l2.next;
            }

            if(carryOver > 0)
            {
                val += carryOver;
            }

            digit = val%10;
            carryOver = Math.floorDiv(val,10);

            temp.next = new ListNode(digit);
            temp = temp.next;

        }

        return ans.next;
    }
}