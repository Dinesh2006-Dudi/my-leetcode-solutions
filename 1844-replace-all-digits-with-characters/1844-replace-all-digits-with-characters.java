class Solution {

    public String rpc(String s)
    {
         StringBuilder res=new StringBuilder();

        int n=s.length();

        for(int i=0;i<n;i++)
        {
            if(Character.isLetter(s.charAt(i)))
            {
                res.append(s.charAt(i));
            }

            else{
                char ch=(char)(s.charAt(i-1)+(s.charAt(i)-'0'));
                res.append(ch);
            }
        }
        return res.toString();
    }
    public String replaceDigits(String s) {
        
        return rpc(s);
    }
}