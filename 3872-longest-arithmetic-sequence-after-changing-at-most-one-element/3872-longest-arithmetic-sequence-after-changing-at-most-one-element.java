class Solution {
    public int longestArithmetic(int[] nums) {
        
        int n=nums.length;

        if(n<=2)
        return n;

        int []left=new int[n];
        int []right=new int[n];


        left[0]=1;

        for(int i=1;i<n;i++)
        {
            if(i>=2 && nums[i]-nums[i-1]==nums[i-1]-nums[i-2])
            {
                left[i]=left[i-1]+1;
            }
            else{
                left[i]=2;
            }
        }

        right[n-1]=1;

        for(int i=n-2;i>=0;i--)
        {
            if(i+2<n && nums[i+1]-nums[i]==nums[i+2]-nums[i+1])
            {
                right[i]=right[i+1]+1;
            }
            else{
                right[i]=2;
            }
        }

        int ans=0;

        for(int i=0;i<n;i++)
        {
            ans=Math.max(ans,left[i]+1);
        }

    
            for (int i = 1; i < n - 1; i++) {
            int leftDiff = nums[i - 1] - nums[i - 2 >= 0 ? i - 2 : i - 1];
            int rightDiff = nums[i + 2 < n ? i + 2 : i + 1] - nums[i + 1];
            int gap = nums[i + 1] - nums[i - 1];

            if (i >= 2 && i + 2 < n
                    && leftDiff == rightDiff
                    && gap == 2 * leftDiff) {
                ans = Math.max(ans, left[i - 1] + 1 + right[i + 1]);
            }

            if (i + 2 < n && gap == 2 * rightDiff) {
                ans = Math.max(ans, 1 + 1 + right[i + 1]);
            }
            if (i >= 2 && gap == 2 * leftDiff) {
                ans = Math.max(ans, left[i - 1] + 1 + 1);
            }
            }

        return Math.min(ans, n);
    }
}