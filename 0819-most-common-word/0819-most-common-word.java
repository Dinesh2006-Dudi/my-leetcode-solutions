class Solution {
    public String mostCommonWord(String paragraph, String[] banned) {
        
        String lc=paragraph.toLowerCase().replaceAll("\\p{P}", " ");
        String []words=lc.split("\\s+");

        HashMap<String, Integer> map = new HashMap<>();

        for(String s:words)
        {
        if(map.containsKey(s))
        {
            map.put(s,map.get(s)+1);
        }
        else{
            map.put(s,1);
        }
        }
        int maxfreq=0;
        String res="";
        HashSet<String> bannedset=new HashSet<>();
            for(String b:banned)
            {
            bannedset.add(b);
            }
            for(String s:map.keySet())
            {
                 int curfreq=map.get(s);
                if(!bannedset.contains(s))
                {
                    if(curfreq>maxfreq)
                    {
                        maxfreq=curfreq;
                        res=s;
                    }
                }
            }
            return res;
        }

}