class MyQueue {

    int[] stack1 = new int[100];
    int[] stack2 = new int[100];

    int top1 = -1;
    int top2 = -1;

    public MyQueue() {
    }
    
    public void push(int x) {
        if (top1 == -1) {
            stack1[++top1] = x;
            return;
        } else if (top1 == stack1.length - 1) {
            System.out.println("Queue is full !");
            return;
        }
        while (top1 != -1) {
            stack2[++top2] = stack1[top1--];
        }
        stack1[++top1] = x;
        while (top2 != -1) {
            stack1[++top1] = stack2[top2--];
        }
    }

    public int pop() {
        if (top1 == -1) {
            return -1;
        }
        return stack1[top1--];
    }

    public int peek() {
        if (top1 >= 0) {
            return stack1[top1];
        }
        return -1;
    }

    public boolean empty() {
        if (top1 == -1) {
            return true;
        } else {
            return false;
        }
    }
}

/**
 * Your MyQueue object will be instantiated and called as such:
 * MyQueue obj = new MyQueue();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.peek();
 * boolean param_4 = obj.empty();
 */