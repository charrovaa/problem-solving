class Solution {
    public int solution(int storey) {
        int stone = 0;
        while (storey > 0) {
            int digit = storey % 10;
            storey /= 10;
            if (digit > 5 || (digit == 5 && storey % 10 >= 5)) {
                stone += 10 - digit;
                storey++;
            } else {
                stone += digit;
            }
        }
        return stone;
    }
}