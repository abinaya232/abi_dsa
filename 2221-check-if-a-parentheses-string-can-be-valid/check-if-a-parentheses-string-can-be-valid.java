class Solution {
    public boolean canBeValid(String s, String locked) {
        int n=locked.length();
        int count=0;
        if(n%2!=0) return false;
        for(int i=0;i<n;i++){
            if(locked.charAt(i)=='0'|| s.charAt(i)=='('){
                count++;
            }
            else{
                count--;
            }
            if(count<0) return false;
        }
        count=0;
        for(int i=n-1;i>=0;i--){
            if(locked.charAt(i)=='0'||s.charAt(i)==')'){
                count++;
            }
            else{
                count--;
            }
            if(count<0) return false;
        }
        return true;
    }
}