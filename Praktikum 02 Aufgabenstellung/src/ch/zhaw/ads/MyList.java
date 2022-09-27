package ch.zhaw.ads;

import java.util.AbstractList;

public class MyList extends AbstractList {
    class ListNode {
        Object data;
        ListNode next;
        ListNode prev;

        ListNode(Object o){
            data = o;
        }
        ListNode(){
        }
    }

    ListNode tail = new ListNode();
    ListNode head = new ListNode();

    public MyList() {
        head.next = tail;
        tail.prev = head;
    }

    @Override
    public boolean add(Object o){
        ListNode newObj = new ListNode(o);
        ListNode lastObject = tail.prev;
        tail.prev = newObj;
        lastObject.next = newObj;
        newObj.prev = lastObject;
        newObj.next = tail;
        return true;
    }

    @Override
    public boolean remove(Object obj){
        ListNode node = head.next;
        boolean hasRemoved = false;
        while (!node.equals(tail) && !hasRemoved){
            if (obj.equals(node.data)) {
                node.next.prev = node.prev;
                node.prev.next = node.next;
                hasRemoved = true;
            }
             node = node.next;
        }
        return hasRemoved;
    }

    @Override
    public boolean isEmpty() {
        return false;
    }

    @Override
    public void clear(){
        head.next = tail;
        tail.prev = head;
    }

    @Override
    public Object get(int index) {
        ListNode node = head.next;
        while ((index > 0) && node != null && !node.equals(tail)){
            node = node.next;
            index--;
        }
        if(node != null) {
            return node.data;
        } else {
            return null;
        }
    }

    @Override
    public int size() {
        ListNode node = head.next;
        int size = 0;
        while (!node.equals(tail)){
            node = node.next;
            size++;
        }
        return size;
    }
}
