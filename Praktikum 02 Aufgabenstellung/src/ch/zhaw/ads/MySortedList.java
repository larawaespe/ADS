package ch.zhaw.ads;

public class MySortedList extends MyList{

    @Override
    @SuppressWarnings("unchecked")
    public boolean add(Object o){
        ListNode newNode = new ListNode(o);
        ListNode actualNode = head.next;
        ListNode prevNode = head;
        ListNode lastObject = tail.prev;
        Comparable newEl = (Comparable)o;
        boolean hasFinished = false;
        while (actualNode != null && ! hasFinished) {
            if(actualNode == tail){
                tail.prev = newNode;
                lastObject.next = newNode;
                newNode.prev = lastObject;
                newNode.next = tail;
                hasFinished = true;
            } else {
                if (newEl.compareTo(actualNode.data) < 0) {
                    prevNode.next = newNode;
                    newNode.prev = prevNode;
                    newNode.next = actualNode;
                    actualNode.prev = newNode;
                    hasFinished = true;
                }
                prevNode = actualNode;
                actualNode = actualNode.next;
            }
        }
        return true;
    }

}
