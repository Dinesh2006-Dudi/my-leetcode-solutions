class Solution {
    public int minMoves(int[] nums) {
        
        int min=Integer.MAX_VALUE;

        for(int a:nums)
        {
            if(a<min)
            {
                min=a;
            }
        }
        int moves=0;

        for(int a:nums)
        {
            moves=moves+a-min;
        }
        return moves;
    }
}