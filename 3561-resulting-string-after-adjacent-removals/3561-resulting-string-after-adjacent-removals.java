class Solution {
    public String resultingString(String s) {
        StringBuilder result=new StringBuilder();

        for(char ch:s.toCharArray()){
            if(result.isEmpty()) {
                result.append(ch);
                continue;
            }
            char top=result.charAt(result.length()-1);
            if(Math.abs(top-ch)==1 || (top=='a' && ch=='z') || (top=='z' && ch=='a')) {
                result.deleteCharAt(result.length()-1);
            }
            else result.append(ch);

        }

        return result.toString();
    }
}