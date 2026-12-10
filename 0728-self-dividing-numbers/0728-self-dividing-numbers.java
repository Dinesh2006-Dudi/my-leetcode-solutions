class Solution {
    public List<Integer> selfDividingNumbers(int left, int right) {
        
        ArrayList<Integer> res=new ArrayList<>();
        for(int i=left;i<=right;i++)
        {
            int curr=i;

            while(curr>0)
            {
                int digit=curr%10;

                if(digit==0 || i%digit!=0)
                {
                    break;
                }
                curr/=10;
            }
                if(curr==0)
                {
                    res.add(i);
                }

        }
        return res;
    }
}