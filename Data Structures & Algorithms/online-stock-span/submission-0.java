class StockSpanner {
    private int[] arr;
    private int size;

    public StockSpanner() {
        arr = new int[10000];
        size = 0;
    }

    public int next(int price) {
        arr[size] = price;
        int i = size - 1;
        while (i >= 0 && arr[i] <= price) {
            i--;
        }
        size++;
        return size - i - 1;
    }
}