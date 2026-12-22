class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        

        Map<String,List<String>> anagrams = new HashMap();
        for(int i =0 ; i<strs.length;i++)
        {
            char[] chars =strs[i].toCharArray();
            Arrays.sort(chars);
            String sorted = new String(chars);
            if(!anagrams.containsKey(sorted))
            {
                anagrams.put(sorted ,new ArrayList());
            }
            anagrams.get(sorted).add(strs[i]);
        }


        return new ArrayList<>(anagrams.values());


    }
}
