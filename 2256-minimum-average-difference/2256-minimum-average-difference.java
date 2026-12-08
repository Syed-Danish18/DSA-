class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        int index=0;
        long diff = Long.MAX_VALUE;
        long sum=0;
        long aver=0;
        for(int i=0;i<n;i++){
            sum+=nums[i];
        }
        for(int k=0;k<n;k++){
            aver+=nums[k];
            long left=(aver/(k+1));
            long right;
            if(k==n-1){
                right=0;
            }
            else{
                right=((sum-aver)/(n-k-1));
            }
            long diff2=Math.abs(left-right);
            if(diff2<diff){
                index=k;
                diff=diff2;
            }
        }
        return index;
    }
}