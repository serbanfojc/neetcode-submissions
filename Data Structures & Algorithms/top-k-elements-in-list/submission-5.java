class Solution {
public static int[] topKFrequent(int[] nums, int k)
{
    Map<Integer,Integer> store = new HashMap<>();
    for(int num : nums)
        {
            store.put(num, store.getOrDefault(num, 0)+1);
        }
                    List<Integer> freq = new ArrayList<>(store.keySet());
            freq.sort((a,b)->store.get(b)-store.get(a));
            int[] result = new int[k];
            for(int i = 0; i < k; i++)
                {
                    result[i] = freq.get(i);
                }
        return result;
}
}
