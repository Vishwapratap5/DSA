class Solution {
    public int evalRPN(String[] tokens) {
        int n=tokens.length;
        int num=0;
        Stack<Integer> st=new Stack<>();
        HashSet<String> set=new HashSet<>(Set.of("+","-","*","/","%","^"));
        for(int i=0;i<n;i++){
            String ch=tokens[i];

            if(!set.contains(ch)){
                st.push(Integer.valueOf(ch));
            }else{
                int opr2=st.pop();
                int opr1=st.pop();

                int res=solve(opr1,opr2,ch);
                st.push(res);
            }    
        }
        return st.pop();
    }

    public int solve(int a, int b,String ch){
        return switch(ch){
            case "+"->a+b;
            case "-"->a-b;
            case "*"->a*b;
            case "/"->a/b;
            case "%"->a%b;
            case "^"->(int)Math.pow(a,b);
            default ->-1;
        };
    }
}