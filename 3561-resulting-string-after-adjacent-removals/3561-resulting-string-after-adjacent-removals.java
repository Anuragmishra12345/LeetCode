class Solution {
    public String resultingString(String s) {
        Deque<Character> stack=new ArrayDeque<>();

        for(char ch:s.toCharArray()){
            if(stack.isEmpty()) {
                stack.push(ch);
                continue;
            }
            char top=stack.peek();
            if(Math.abs(top-ch)==1 || (top=='a' && ch=='z') || (top=='z' && ch=='a')) stack.pop();
            else stack.push(ch);

        }

        StringBuilder result=new StringBuilder();
        for(char ch:stack) result.insert(0,ch);

        return result.toString();
    }
}