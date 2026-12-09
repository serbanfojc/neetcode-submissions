class Solution {
public static List<List<String>> groupAnagrams(String[] strs)
{
    Map<String, List<String>> store = new HashMap<>();
    for(String word : strs)
        {
            char[] chars = word.toCharArray();
            Arrays.sort(chars);
            String key = Arrays.toString(chars);
            if(!store.containsKey(key))
                {
                    store.put(key, new ArrayList<>());
                }
            store.get(key).add(word);
        }
        return new ArrayList<>(store.values());
}
}
