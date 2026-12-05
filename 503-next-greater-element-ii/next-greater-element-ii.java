class Solution {
    public int[] nextGreaterElements(int[] nums) {
        
        int n=nums.length;
        Stack<Integer> st=new Stack<>();
        Stack<Integer> temp=new Stack<>();
        int[] ans=new int[n];
        Arrays.fill(ans,-1);
        for(int i=0;i<n;i++){
            int current=nums[i];

            while((!st.isEmpty()) && current>nums[st.peek()]){
                int index=st.pop();
                ans[index]=current;
            }
            st.push(i);
        }

        if(!st.isEmpty()){
            for(int i=0;i<n;i++){
                int current=nums[i];
                while((!st.isEmpty()) && current>nums[st.peek()]){
                    int index=st.pop();
                    ans[index]=current;
                }
                st.push(i);
            }
        }

        return ans;
    }
}