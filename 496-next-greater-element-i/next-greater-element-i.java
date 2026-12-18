class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int n=nums2.length;
        Stack<Integer> st=new Stack<>();
        int[] res=new int[nums1.length];
        Arrays.fill(res,-1);
        HashMap<Integer,Integer> map=new HashMap<>();

        for(int i=0;i<n;i++){
            int current=nums2[i];

            while((!st.isEmpty()) && current>nums2[st.peek()]){
                int index=st.pop();
                map.put(nums2[index],current);
            }
            st.push(i);
        }
        
        for (int i = 0; i < nums1.length; i++) {
            if (map.containsKey(nums1[i])) {
                res[i] = map.get(nums1[i]);
            }
        }
        return res;
    }
}



/*class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int n = nums2.length;

        Stack<Integer> st = new Stack<>();
        int[] res = new int[nums1.length];

        Arrays.fill(res, -1);

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            int current = nums2[i];

            while (!st.isEmpty() && current > nums2[st.peek()]) {
                int index = st.pop();
                map.put(nums2[index], current);
            }

            st.push(i);
        }

        for (int i = 0; i < nums1.length; i++) {
            if (map.containsKey(nums1[i])) {
                res[i] = map.get(nums1[i]);
            }
        }

        return res;
    }
}
*/