class Solution {
    public int[] dailyTemperatures(int[] arr) {
        int n=arr.length;
        int[] res=new int[n];
        Stack<Integer> st=new Stack<>();

        for(int i=0;i<n;i++){
            int current=arr[i];

            while((!st.isEmpty()) && current>arr[st.peek()]){
                int index=st.pop();
                res[index]=i-index;
            }
            st.push(i);
        }

        return res;
    }
}