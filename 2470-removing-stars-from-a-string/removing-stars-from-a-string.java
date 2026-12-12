class Solution {
    public String removeStars(String s) {
        Stack<Character> st=new Stack<>();
        int top=-1;
        char[] c=s.toCharArray();
        for(char c1:c){
            if(c1!='*'){
                st.push(c1);
                top++;
            }
            else {
                st.pop();
                top--;
            }
        }
        StringBuilder a=new StringBuilder();
        while(top>-1){
            a.append(st.pop());
            top--;
        }
        return a.reverse().toString();
    }
}