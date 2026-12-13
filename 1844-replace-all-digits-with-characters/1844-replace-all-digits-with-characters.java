class Solution {
    public String replaceDigits(String s) {
        StringBuilder result=new StringBuilder();

        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(Character.isDigit(ch)){
                result.append((char)(result.charAt(i-1)+(ch-'0')));
            }
            else result.append(ch);
        }
        return result.toString();
    }
}