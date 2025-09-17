class Solution {
    public int[] twoSum(int[] nums, int target) 
    {
        int[] index = new int[2];
        int toFind;
        int size = nums.length;
        for (int i=0; i < size; i++)
        {
            toFind = target - nums[i];
            for (int j = i+1; j < size; j++)
            {
                if (nums[j] == toFind)
                {
                    index[0] = i;
                    index[1] = j;
                    return index;
                }
            }
        }
        return index;
    }
}