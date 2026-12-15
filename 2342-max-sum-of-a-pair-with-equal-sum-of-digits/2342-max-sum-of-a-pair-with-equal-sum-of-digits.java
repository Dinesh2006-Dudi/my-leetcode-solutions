class Solution {
    public int maximumSum(int[] nums) {
        
        int m=-1;
        HashMap<Integer,Integer> map=new HashMap<>();

        for(int i=0;i<nums.length;i++)
        {
            int key=0;
            int temp=nums[i];
            while(temp!=0)
            {
                int digits=temp%10;
                key+=digits;
                temp/=10;
            }

        if(!map.containsKey(key))
        {
            map.put(key,nums[i]);
        }

        else{

            m=Math.max(m,map.get(key)+nums[i]);
            map.put(key,Math.max(map.get(key),nums[i]));

        }
        }
        return m;
    }
}