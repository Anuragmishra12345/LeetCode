class Solution {
    public int minDeletion(String s, int k) {
        int[] freq=new int[26];
        for(char ch:s.toCharArray()){
            freq[ch-'a']++;
        }
        Arrays.sort(freq);
        int result=0;
        for(int i=25-k;i>=0;i--) result+=freq[i];
        return result;
    }
}