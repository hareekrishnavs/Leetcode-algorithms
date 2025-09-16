class Solution {
    public boolean isPalindrome(int x) 
    {
        if(x < 0)
        {
            return false;
        }   
        int palindrome = 0;
        int tempx = x;
        int remainder;
        while (true)
        {
            remainder = tempx%10;
            palindrome = (palindrome * 10) + remainder;
            tempx = (tempx - remainder)/10;
            if(tempx == 0)
            {
                break;
            }
        }
        return palindrome == x ? true : false;
    }
}