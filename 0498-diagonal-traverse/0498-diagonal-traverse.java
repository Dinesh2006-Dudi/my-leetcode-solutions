class Solution {
    public int[] findDiagonalOrder(int[][] mat) {

        int m=mat.length;
        int n=mat[0].length;
        
        HashMap<Integer,List<Integer>> map = new HashMap<>();

        for(int i=0;i<m;i++)
        {
            for(int j=0;j<n;j++)
            {
                int key=i+j;

                if(!map.containsKey(key))
                {
                    map.putIfAbsent(key,new ArrayList<>());
                }
                    map.get(key).add(mat[i][j]);
                

            }
        }

                int []arr=new int[m*n];
                int idx=0;

                for(int i=0;i<=m+n-2;i++)
                {
                    List<Integer> res=map.get(i);

                    if(i%2==0)
                    {
                        for(int k=res.size()-1;k>=0;k--)
                        {
                            arr[idx++]=res.get(k);
                        }
                    }
                    else{
                        for(int v:res)
                        {
                            arr[idx++]=v;
                        }
                    }
                }

        
        return arr;

    }
}