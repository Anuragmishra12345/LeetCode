class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        Map<Character,Set<Character>> map=new HashMap<>();

        for(char[] m:mappings){
            map.computeIfAbsent(m[0],k->new HashSet<>()).add(m[1]);
        }

        for(int i=0;i<=s.length()-sub.length();i++){
            int idx=i;
            for(int j=0;j<sub.length();j++){
                char a=s.charAt(idx);
                char b=sub.charAt(j);
                if(a!=b && (!map.containsKey(b) || !map.get(b).contains(a))) break;
                if(j==sub.length()-1) return true;
                idx++;
            }
        }
        return false;
    }
}