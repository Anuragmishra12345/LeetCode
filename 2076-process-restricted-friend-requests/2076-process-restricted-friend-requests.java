class Solution {
    class DisjointSet{
        int[] size;
        int[] parent;

        DisjointSet(int n){
            size=new int[n];
            parent=new int[n];

            for(int i=0;i<n;i++){
                size[i]=1;
                parent[i]=i;
            }
        }

        int findUPar(int node){
            if(node==parent[node]) return node;

            int p=findUPar(parent[node]);
            parent[node]=p;
            return p;
        }

        void unionBySize(int u, int v){
            int pu=findUPar(u);
            int pv=findUPar(v);

            if(pu==pv) return;
            if(size[pu]<size[pv]){
                parent[pu]=pv;
                size[pv]+=size[pu];
            }
            else{
                parent[pv]=pu;
                size[pu]+=size[pv];
            }
        }
    }
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        boolean[] result=new boolean[requests.length];

        DisjointSet ds=new DisjointSet(n);

        for(int i=0;i<requests.length;i++){
            int pu=ds.findUPar(requests[i][0]);
            int pv=ds.findUPar(requests[i][1]);

            if(pu==pv){
                result[i]=true;
                continue;
            }

            boolean canBeFriend=true;

            for(int[] res:restrictions){
                int px=ds.findUPar(res[0]);
                int py=ds.findUPar(res[1]);

                if((px==pu && py==pv) || (px==pv && py==pu)){
                    canBeFriend=false;
                    break;
                }
            }

            if(canBeFriend){
                ds.unionBySize(pu,pv);
                result[i]=true;
            }
        }
        return result;
    }
}