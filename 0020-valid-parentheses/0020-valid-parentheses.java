class Solution {
    public boolean isValid(String s) {
        Stack<Character> st =new Stack<>();

        char[] arr = s.toCharArray();

        for(char ch: arr){
            if(ch == '(' || ch == '[' || ch == '{'){
                st.push(ch);
            }else{
                if (st.isEmpty()) {
                    return false;
                }
            
            char top = st.peek();

            if(ch==')' &&  top=='(' || ch==']' &&  top=='[' || ch=='}' &&  top=='{' ){
                st.pop();
            }else{
                return false;
            }
        }
        }
        return st.isEmpty(); 
    }
}