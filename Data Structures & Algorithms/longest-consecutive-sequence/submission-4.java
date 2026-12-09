class Solution {
public static int longestConsecutive(int[] nums)
{
    int bestTracker = 0;
    Set<Integer> store = new HashSet<>();

    for(int num : nums)
        {
            store.add(num);
        }
    for(int num : store)
        {
            if(!store.contains(num-1))
                {
                    int current = num;
                    int length = 1;
                    while(store.contains(current+1))
                        {
                            current++;
                            length++;
                        }
                        bestTracker = Math.max(bestTracker, length);
                }
        }
        return bestTracker;
}
}
