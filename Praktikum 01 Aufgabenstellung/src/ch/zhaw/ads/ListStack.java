package ch.zhaw.ads;

import java.util.ArrayList;
import java.util.List;

public class ListStack implements Stack {
    private List<Object> stack = new ArrayList<>();
    private int capacity = 100;

    @Override
    public void push(Object x) throws StackOverflowError {
        if (stack.size() < capacity){
           stack.add(x);
        } else {
            throw new StackOverflowError();
        }
    }

    @Override
    public Object pop() {
        if (stack.isEmpty()){
            return null;
        }
        return stack.remove(stack.size() -1);
    }

    @Override
    public boolean isEmpty() {
        return stack.isEmpty();
    }

    @Override
    public Object peek() {
        if (isEmpty()) {
            return null;
        }
        return stack.get(stack.size() -1);
    }

    @Override
    public void removeAll() {
        stack.clear();
    }

    @Override
    public boolean isFull() {
        return stack.size() == capacity;
    }
}