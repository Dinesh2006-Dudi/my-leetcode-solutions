class Solution {

public String mul(String num1, String num2)
{
     int m=num1.length();
        int n=num2.length();

        int arr[]=new int[m+n];

        for(int i=m-1;i>=0;i--)
        {
            for(int j=n-1;j>=0;j--)
            {
                int prod=(num1.charAt(i)-'0')*(num2.charAt(j)-'0');

                int p1=i+j,p2=i+j+1;

                int sum=prod+arr[p2];

                arr[p2]=sum%10;
                arr[p1]+=sum/10;
                
            }
        }    

        StringBuilder sb=new StringBuilder();

        for(int x:arr)
        {
            if(!(sb.length()==0 && x==0))
            {
                sb.append(x);
            }
        }
        return sb.length()==0? "0": sb.toString();
}

    public String multiply(String num1, String num2) {
        
       return mul(num1,num2);

        }
}