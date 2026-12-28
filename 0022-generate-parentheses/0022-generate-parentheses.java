class Solution {
    List<String> ans=new ArrayList<>();
    public List<String> generateParenthesis(int n) {
         solve(n,0,0,"");
         return ans;

    }
    void solve(int n,int op,int cl,String s){
        if(s.length()==2*n){
            ans.add(s);
            return;
        }
        if(op<n){
            solve(n,op+1,cl,s+"(");
        }
        if(cl<op){
            solve(n,op,cl+1,s+")");
        }
    }
}