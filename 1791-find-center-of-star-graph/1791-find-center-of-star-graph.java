class Solution {
    public int findCenter(int[][] edges) {
        int one=edges[0][0];
        int two=edges[0][1];

        int three=edges[1][0];
        int four=edges[1][1];

        if(one==three) return one;
        if(one==four) return one;
        if(two==three) return two;
        return two;
    }
}