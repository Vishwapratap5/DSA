class Solution {
    public int[] finalPrices(int[] prices) {
        int n=prices.length;
        int[] res=Arrays.copyOf(prices,n);
        Stack<Integer> st=new Stack<>();

        for(int i=0;i<n;i++){
            int current=prices[i];

            while((!st.isEmpty()) && current<=prices[st.peek()]){
                int index=st.pop();
                res[index]=prices[index]-current;
            }
            st.push(i);
        }

        return res;

    }
}