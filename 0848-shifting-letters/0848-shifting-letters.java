class Solution {

    public String sl(String s, int[] shifts)
    {
        int n=s.length();
        char[] arr=s.toCharArray();
        long total=0;

        for(int i=n-1;i>=0;i--)
        {
            total=(total+shifts[i])%26;
            arr[i]=(char)((s.charAt(i)-'a'+total)%26+'a');
        }
        return new String(arr);
    }
    public String shiftingLetters(String s, int[] shifts) {
        
        return sl(s,shifts);
    }
}