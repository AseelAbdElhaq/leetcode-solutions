class MinStack {
    Deque<Integer> stack;
    Deque<Integer> preMin;

    int min;

    public MinStack() {
        stack = new ArrayDeque();
        preMin = new ArrayDeque();
    }

    public void push(int value) {
        if (stack.isEmpty()) {
            min = value;

        } else {
            if (value <= min) {
                preMin.push(min);
                min = value;
            }
        }

         stack.push(value);


    }

    public void pop() {
        if (!stack.isEmpty()) {
            if ((stack.peek() == min)&& !preMin.isEmpty()) {
                min = preMin.peek();
                preMin.pop();
            }
                 stack.pop();


        }

    }

    public int top() {
    if (stack.isEmpty()) {
        throw new RuntimeException("Stack is empty");
    }
    return stack.peek();
}

    public int getMin() {
        return min;
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(value);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */