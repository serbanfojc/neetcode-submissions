class Solution {
public boolean isPalindrome(String s) 
{
    s = s.toLowerCase().replaceAll("[^a-z0-9]","");

    int rightP = 0;
    int leftP = s.length()-1;
    while(rightP < leftP)
        {
            if(s.charAt(rightP) != s.charAt(leftP))
                {
                    return false;
                }
                rightP++;
                leftP--;
        }
        return true;
}
}
