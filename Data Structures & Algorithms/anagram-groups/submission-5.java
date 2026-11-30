class Solution {
public static List<List<String>> groupAnagrams(String[] strs)
{
    Map<String, List<String>> list = new HashMap<>();
    for(String word : strs)
        {
            char[] chars = word.toCharArray();
            Arrays.sort(chars);
            String key = new String(chars);
            if(!list.containsKey(key))
                {
                    list.put(key, new ArrayList<>());
                }
                list.get(key).add(word);
        }
        return new ArrayList<>(list.values());
}
}
