class Solution {
    long[] dp;
    int k;
    int n;
    public long minimumCost(int[] nums, int[] cost, int k) {
        n=nums.length;
        dp=new long[n];
        Arrays.fill(dp,-1);

        this.k=k;
        int[] prefixN=new int[n];
        int[] prefixC=new int[n];
        prefixN[0]=nums[0];
        prefixC[0]=cost[0];

        for(int i=1;i<n;i++){
            prefixN[i]=prefixN[i-1]+nums[i];
            prefixC[i]=prefixC[i-1]+cost[i];
        }
        return dfs(prefixN,prefixC,0);
    }

    long dfs(int[] prefixN, int[] prefixC,int l){
        if(l==n) return 0;
        if(dp[l]!=-1) return dp[l];


        long cost=Long.MAX_VALUE;
        long suffixCost=prefixC[n-1];
        if(l!=0){
            suffixCost-=prefixC[l-1];
        }
        for(int i=l;i<n;i++){
            long c=prefixC[i];
            if(l!=0){
                c-=prefixC[l-1];
            }
            long currCost=prefixN[i]*c+k*suffixCost;
            cost=Math.min(cost,currCost+dfs(prefixN,prefixC,i+1));
        }

        return dp[l]=cost;
    }
}