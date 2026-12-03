class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        List<List<Integer>> adj=new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }

        int[] indegree=new int[n];

        for(int i=0;i<beforeItems.size();i++){
            for(int b:beforeItems.get(i)){
                adj.get(b).add(i);
                indegree[i]++;
            }
        }
        Queue<Integer> q=new LinkedList<>();

        int[] result=new int[n];
        int idx=0;
        for(int i=0;i<n;i++){
            if(indegree[i]==0) q.offer(i);
        }

        while(!q.isEmpty()){
            int node=q.poll();
            result[idx++]=node;

            for(int next:adj.get(node)){
                indegree[next]--;
                if(indegree[next]==0){
                    q.offer(next);
                }
            }
        }

        if(idx!=n) return new int[0];

        for(int i=0;i<n;i++){
            if(group[i]==-1) group[i]=m++;
        }

        List<List<Integer>> combined=new ArrayList<>();

        for(int i=0;i<m;i++) combined.add(new ArrayList<>());

        for(int node:result){
            combined.get(group[node]).add(node);
        }

         List<List<Integer>> groupAdj = new ArrayList<>();

        for(int i = 0; i < m; i++){
            groupAdj.add(new ArrayList<>());
        }

        int[] groupIndegree = new int[m];

        for(int i = 0; i < n; i++){
            for(int b : beforeItems.get(i)){

                // Only consider inter-group dependencies
                if(group[b] != group[i]){
                    groupAdj.get(group[b]).add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        // Step 6: Group-level topological sorting
        int[] groupOrder = new int[m];
        int gidx = 0;

        for(int i = 0; i < m; i++){
            if(groupIndegree[i] == 0){
                q.offer(i);
            }
        }

        while(!q.isEmpty()){
            int node = q.poll();
            groupOrder[gidx++] = node;

            for(int next : groupAdj.get(node)){
                groupIndegree[next]--;

                if(groupIndegree[next] == 0){
                    q.offer(next);
                }
            }
        }

        // Detect group-level cycle
        if(gidx != m) return new int[0];

        // Step 7: Merge items according to group order
        idx = 0;

        for(int g : groupOrder){
            for(int node : combined.get(g)){
                result[idx++] = node;
            }
        }

        return result;
    }
}