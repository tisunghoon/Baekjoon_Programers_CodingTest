class Solution {
    public int solution(int[] players, int m, int k) {
        int n = players.length;
        int[] expire = new int[n]; // expire[i]: i시에 반납되는 서버 수
        int active = 0;            // 현재 운영 중인 증설 서버 수
        int answer = 0;            // 누적 증설 횟수

        for (int i = 0; i < n; i++) {
            // 1. 운영 시간(k시간)이 끝난 서버 반납
            active -= expire[i];

            // 2. 현재 시간대에 필요한 최소 서버 수 계산
            int needed = players[i] / m;

            // 3. 부족한 만큼만 증설하고 k시간 뒤 반납 예약
            if (active < needed) {
                int added = needed - active;
                answer += added;
                active += added;

                if (i + k < n) {
                    expire[i + k] += added;
                }
            }
        }

        return answer;
    }
}