class Solution {
    public int secondHighest(String s) {
        int firstMax=-1;
        int secondMax=-1;

        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);

            if(Character.isDigit(ch)){
              
                int num=ch-'0';

                if(num>firstMax){
                    secondMax=firstMax;
                    firstMax=num;
                }else if(firstMax>num && secondMax<num){
                    secondMax=num;
                }
            }
        }
        return secondMax;
    }
}