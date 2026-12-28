class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> st = new Stack<>();
        for(int i=0;i< tokens.length;i++){
            String s = tokens[i];
            if(s.equals("+")){
                int second = st.pop();
                int first = st.pop();
                int sum = first + second;
                //st.push(first);
                st.push(sum);
            }else if(s.equals("-")){
                int second = st.pop();
                int first = st.pop();
                int sum = first - second;
                //st.push(first);
                st.push(sum);
            }else if(s.equals("*")){
                int second = st.pop();
                int first = st.pop();
                int sum = first * second;
                //st.push(first);
                st.push(sum);
            }else if(s.equals("/")){
                int second = st.pop();
                int first = st.pop();
                int sum = first / second;
                //st.push(first);
                st.push(sum);
            }else{
                int num = Integer.parseInt(s);
                st.push(num);
            }
        }
        return st.pop();
    }
}
