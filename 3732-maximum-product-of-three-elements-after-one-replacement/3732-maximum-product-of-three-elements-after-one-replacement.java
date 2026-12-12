class Solution {
    public long maxProduct(int[] nums) {
        
        int n=nums.length;
        long first=0;
        long second=0;
        for(int i=0;i<n;i++)
        {
            long x=Math.abs((long)nums[i]);
           
           if(x>first)
           {
                second=first;
                first=x;
           }
           else if(x>second)
           {
            second=x;
           }
        }
        return first*second*100000;
    }
}