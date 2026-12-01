class Solution {
    public int solution(int storey) {
        int stone = 0;
        char[] charNums = String.valueOf(storey).toCharArray();
        int[] nums = new int[charNums.length];
        for (int i = 0; i < nums.length; i++) nums[i] = charNums[i] - '0';
        for (int i = nums.length - 1; i >= 0; i--) {
            if (nums[i] < 5 || (nums[i] == 5 && (i == 0 || nums[i - 1] < 5))) {
                stone += nums[i];
            } else {
                if (nums[i] != 10) {
                    stone += 10 - nums[i];
                }
                if (i > 0) nums[i - 1] += 1;
                else return ++stone;
            }
        }
        return stone;
    }
}