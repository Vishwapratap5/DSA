class Solution {
    public String removeDuplicates(String s, int k) {
       Stack<Character> st = new Stack<>();
        Stack<Integer> count = new Stack<>();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (!st.isEmpty() && st.peek() == ch) {
                int curr = count.peek() + 1;

                if (curr == k) {
                    for (int j = 0; j < k - 1; j++) {
                        st.pop();
                        count.pop();
                    }
                } else {
                    st.push(ch);
                    count.push(curr);
                }
            } else {
                st.push(ch);
                count.push(1);
            }
        }

        StringBuilder sb = new StringBuilder();
        while (!st.isEmpty()) {
            sb.append(st.pop());
        }
        return sb.reverse().toString();
    }
}