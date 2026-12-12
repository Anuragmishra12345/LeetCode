class Solution {
    public long maxProduct(int[] nums) {
        long max1=-1;
        long max2=-1;

        for(int num:nums){
            int abs=Math.abs(num);
            if(abs>=max1){
                max2=max1;
                max1=abs;
            }
            else if(abs>max2) max2=abs;
        }
        return max1*max2*100000;
    }
}