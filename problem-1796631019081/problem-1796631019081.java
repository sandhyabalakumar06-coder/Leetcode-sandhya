// Last updated: 12/7/2026, 1:40:19 PM
1class Solution {
2    public boolean isValid(String s) {
3        Stack<Character> st = new Stack<>();
4        for(char ch:s.toCharArray()){
5            if(ch=='['||ch=='('||ch=='{'){
6                st.push(ch);
7            }else{
8                if(st.isEmpty()){
9                    return false;
10                }
11                char top = st.peek();
12                if(ch==']'&&top=='['||
13                    ch==')'&&top=='('||
14                    ch=='}'&&top=='{'){
15                        st.pop();
16                        continue;
17                }
18            return false;
19            }
20        }
21        return st.isEmpty();
22    }
23}