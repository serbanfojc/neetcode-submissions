class Solution 
{
public static boolean hasDuplicate(int[] nums)
{
    Set<Integer> dup = new HashSet<>();
    for(int num : nums)
        {
            if(!dup.contains(num))
                {
                    dup.add(num);
                }
            else
                {
                    return true;
                }
        }
        return false;
}
}