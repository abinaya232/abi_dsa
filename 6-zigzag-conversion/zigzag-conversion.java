class Solution {
    public String convert(String s, int numRows) {
        if(numRows==1) return s;
        String[] arr= new String[numRows];
        Arrays.fill(arr,"");
        int row=0;
        int direction=1;
        for(int i=0;i<s.length();i++){
            arr[row]+=s.charAt(i);
            if(row==0){
                direction=1;
            }
            if(row==numRows-1){
                direction=-1;
            }
            row=row+direction;
        }

        String res="";
        for(int i=0;i<numRows;i++){
            res+=arr[i];
        }
        return res;
    }
}