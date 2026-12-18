class Solution {
    public boolean isValid(String s) {
        Deque<Character> st = new ArrayDeque<>();
        for(int i=0; i<s.length(); i++){
            if(st.peek()!=null && ((st.peek() == '(' && s.charAt(i) == ')') ||
            (st.peek() == '{' && s.charAt(i) == '}') ||
            (st.peek() == '[' && s.charAt(i) == ']'))) {
               st.pop();
            }
            else{
                st.push(s.charAt(i));
            }
        }
        if(st.size()==0)
            return true;

        return false;
    }
}
