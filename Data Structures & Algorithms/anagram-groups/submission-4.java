class Solution {
public List<List<String>> groupAnagrams(String[] strs) 
{
    Map<String, List<String>> store = new HashMap<>();
    for(int i = 0; i < strs.length; i++)
        {
            char[] chars = strs[i].toCharArray();
            Arrays.sort(chars);
            String key = new String(chars);
            if(!store.containsKey(key))
                {
                    store.put(key, new ArrayList<>());
                }
                store.get(key).add(strs[i]);
        }
        return new ArrayList<>(store.values());
}
}
