class StockSpanner {
    Stack<Integer> s = new Stack<>();
    int[] prices = new int[10000];
    int index = 0;
    public StockSpanner() {
    }
    public int next(int price) {
        prices[index] = price;
        while (!s.isEmpty() && prices[s.peek()] <= prices[index]) {
            s.pop();
        }
        int span;
        if (s.isEmpty()) {
            span = index + 1;
        } else {
            span = index - s.peek();
        }
        s.push(index);
        index++;
        return span;
    }
}

/**
 * Your StockSpanner object will be instantiated and called as such:
 * StockSpanner obj = new StockSpanner();
 * int param_1 = obj.next(price);
 */