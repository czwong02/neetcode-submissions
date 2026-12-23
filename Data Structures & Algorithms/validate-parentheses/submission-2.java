class Solution {
    public boolean isValid(String s) {
        Stack<Character> st=new Stack();
        for(char x: s.toCharArray()) {
            if(x=='{'||x=='['||x=='(') {
                st.push(x);
            } else {
                if(st.isEmpty()) return false;
                char a=st.pop();
                if((a=='{'&&x!='}')||(a=='['&&x!=']')||(a=='('&&x!=')'))return false;
            }
        }
        return st.isEmpty();
    }
}
