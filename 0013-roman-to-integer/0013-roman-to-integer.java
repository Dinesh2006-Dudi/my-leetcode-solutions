class Solution {

    public int getval(char ch)
    {
        switch(ch)
        {
            case 'I' : return 1;
            case 'V' : return 5;
            case 'X' : return 10;
            case 'L' : return 50;
            case 'C' : return 100;
            case 'D' : return 500;
            case 'M' : return 1000;
            default : return 0;
        }
    }

    public int conv(String s)
    {
        int sum=0;
        int n=s.length();
        for(int i=0;i<n;i++)
        {
            int curr=getval(s.charAt(i));

            if(i==n-1)
            {
                sum+=curr;
            }
            else{
            int next=getval(s.charAt(i+1));
            if(curr<next)
            {
                sum-=curr;
            }
            else{
                sum+=curr;
            }
            }
        }
        return sum;
                    
    }
    
    public int romanToInt(String s) {
        
        return conv(s);
    }
}