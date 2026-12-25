class Solution {
    public int trap(int[] arr) {
        int n=arr.length;
        int lMax=0;
        int rMax=0;
        int l=0;
        int r=n-1;
        int ans=0;

        while(l<r){
            lMax=Math.max(lMax,arr[l]);
            rMax=Math.max(rMax,arr[r]);

            if(lMax<rMax){
                ans+=(lMax-arr[l]);
                l++;
            }else{
                ans+=(rMax-arr[r]);
                r--;
            }
        }
        return ans;
    }
}