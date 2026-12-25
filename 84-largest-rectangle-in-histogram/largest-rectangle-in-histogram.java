class Solution {
    public int largestRectangleArea(int[] arr) {
        int n=arr.length;
        int area=0;
        int max=0;

        int[] nse=NSE(arr);
        int[] pse=PSE(arr);

        for(int i=0;i<n;i++){
            area=(nse[i]-pse[i]-1)*arr[i];
            max=Math.max(max,area);
        }
        return max;
    }

    public int[] NSE(int[] arr){
        int n=arr.length;
        int[] res=new int[n];
        Arrays.fill(res,n);

        Stack<Integer> st=new Stack<>();

        for(int i=0;i<n;i++){
            int current=arr[i];

            while((!st.isEmpty()) && current<arr[st.peek()]){
                res[st.pop()]=i;
            }
            st.push(i);
        }
        return res;
    }

    public int[] PSE(int[] arr){
        int n=arr.length;
        int[] res=new int[n];
        Arrays.fill(res,-1);

        Stack<Integer> st=new Stack<>();

        for(int i=n-1;i>=0;i--){
            int current=arr[i];

            while((!st.isEmpty()) && current<arr[st.peek()]){
                res[st.pop()]=i;
            }
            st.push(i);
        }
        return res;
    }
}