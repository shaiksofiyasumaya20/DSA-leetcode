class Solution {
    public String removeDuplicates(String s) {
        StringBuilder stck  = new StringBuilder();
        for(char ch:s.toCharArray())
        {
            int n=stck.length();
            if(n>0 && stck.charAt(n-1)==ch)
            {
                stck.deleteCharAt(n-1);
            }
            else
            {
            stck.append(ch);
            }
        }
        return stck.toString();
        
    }
}