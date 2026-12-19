class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int i=0;
        for(String word:words){
            if(i+word.length()>s.length()) return false;
            for(char ch:word.toCharArray()){
                if(i<s.length() && s.charAt(i)!=ch ) return false;
                i++;
            }
            if(i==s.length()) return true;
        }
        return i==s.length()?true:false;
    }
}