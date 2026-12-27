
class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer> st = new Stack<>();
        for(int i = 0; i < operations.length; i++) {
            String op = operations[i];
            if(op.equals("C")) {
                st.pop();

            }
            else if(op.equals("D")) {
                int top = st.peek();
                st.push(top * 2);
            }
            else if(op.equals("+")) {
                int first = st.pop();
                int second = st.peek();
                int sum = first + second;
                st.push(first);
                st.push(sum);
            }
            else {
                int num = Integer.parseInt(op);
                st.push(num);
            }
        }
        int total = 0;
        for(int score : st) {
            total += score;
        }
        return total;
    }
}