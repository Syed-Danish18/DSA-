class Solution {
    public boolean backspaceCompare(String s, String t) {
        Stack<Character> st=new Stack<>();
        Stack<Character> stc=new Stack<>();
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='#'){
                if(!st.isEmpty()){
                    st.pop();
                }

            }
            else{
                st.push(s.charAt(i));
            }
        }
        for(int i=0;i<t.length();i++){
            if( t.charAt(i)=='#'){
                if(!stc.isEmpty()){
                    stc.pop();
                }
            }
            else{
                stc.push(t.charAt(i));
            }
        }
        if(st.equals(stc)){
            return true;
        }
        return false;        
    }
}