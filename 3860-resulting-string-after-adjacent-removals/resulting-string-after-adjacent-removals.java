class Solution {
    public String resultingString(String s) {
        Deque<Character> stack=new ArrayDeque<>();
        stack.push(s.charAt(0));
        for(int i=1;i<s.length();i++){
            if(!stack.isEmpty() &&
            (Math.abs(s.charAt(i) - stack.peek())==1 || Math.abs(s.charAt(i) - stack.peek())==25)){
                stack.pop();
            }
            else{
                stack.push(s.charAt(i));
            }
            

        }
        char [] ans=new char[stack.size()];
        for(int i=ans.length-1; i>= 0 ;i--){
            ans[i]=stack.pop();
        }

        return new String(ans);
    }
}