class Solution {
    public int lengthOfLastWord(String s) {
        

        if(s.length()==0)
        return 0;
        String d=s.trim().replaceAll("\\s+", " ");
        int len=0;

        for(int i=d.length()-1;i>=0;i--)
        {
            char ch=d.charAt(i);
            if(ch!=' ')
            {
                len++;
            }
            else{
                return len;
            }
        }
        return len;
    }
}