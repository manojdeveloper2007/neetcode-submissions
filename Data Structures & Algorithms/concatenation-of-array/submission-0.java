class Solution {
    public int[] getConcatenation(int[] nums) {

        int n = 2 * (nums.length);

        int[] newArr = new int[n];

        for (int i = 0;i < n;i++) {
            if (i >= (nums.length)) {
                newArr[i] = nums[i - nums.length]; 
            }

            else{
                newArr[i] = nums[i];
            }
        }

        return newArr;
    }
}