class Solution {
public List<List<String>> groupAnagrams(String[] strs) 
{
    Map<String, List<String>> sublist = new HashMap<>();
    for(int i = 0; i < strs.length; i++)
        {
            char[] chars = strs[i].toCharArray();
            Arrays.sort(chars);
            String key = new String(chars);
            if(!sublist.containsKey(key))
                {
                    sublist.put(key, new ArrayList<>());
                }
                sublist.get(key).add(strs[i]);
        }
        return new ArrayList<>(sublist.values());
}
}
