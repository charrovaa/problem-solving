class Solution {
    public long solution(int[] weights) {
        long answer = 0;
        long[] people = new long[1000 + 1];
        for (int w : weights) people[w]++;
        for (int i = 100; i <= 1000; i++) {
            if (people[i] != 0 && i % 2 == 0 && people[i / 2] != 0) answer += people[i] * people[i / 2];
            if (people[i] != 0 && i % 3 == 0 && people[i / 3 * 2] != 0) answer += people[i] * people[i / 3 * 2];
            if (people[i] != 0 && i % 4 == 0 && people[i / 4 * 3] != 0) answer += people[i] * people[i / 4 * 3];
        }
        for (long p : people) {
            if (p != 0) answer += p * (p - 1) / 2;
        }
        return answer;
    }
}