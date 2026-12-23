class Solution {
    public int scoreOfParentheses(String s) {
        Stack<Integer> st= new Stack<>();
        int count=0;

        for(char c :s.toCharArray()){
            int val=0;
            if(c=='('){
                st.push(0);
            }
            else{
                while(st.peek()!=0){
                    val+=st.pop();
                }
                if(val==0){
                    val=1;
                }
                else{
                    val=2*val;
                }
                st.pop();
                st.push(val);
            }
        }
        while(!st.isEmpty()){
            count+=st.pop();
        }
        return count;
    }
}