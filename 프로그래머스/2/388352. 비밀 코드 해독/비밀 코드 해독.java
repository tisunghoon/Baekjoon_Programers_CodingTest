class Solution {
    public int solution(int n, int[][] q, int[] ans) {
        int m = q.length;
        int[] qMask = new int[m];

        // 각 시도(q[i])를 비트마스크로 변환
        for (int i = 0; i < m; i++) {
            int mask = 0;
            for (int num : q[i]) {
                mask |= (1 << num);
            }
            qMask[i] = mask;
        }

        int answer = 0;

        // 1부터 n까지 서로 다른 5개의 숫자 조합을 모두 생성
        for (int a = 1; a <= n - 4; a++) {
            for (int b = a + 1; b <= n - 3; b++) {
                for (int c = b + 1; c <= n - 2; c++) {
                    for (int d = c + 1; d <= n - 1; d++) {
                        for (int e = d + 1; e <= n; e++) {
                            int candMask = (1 << a) | (1 << b) | (1 << c) | (1 << d) | (1 << e);

                            if (isValid(candMask, qMask, ans)) {
                                answer++;
                            }
                        }
                    }
                }
            }
        }

        return answer;
    }

    // 후보 조합이 모든 시도의 응답(ans)과 일치하는지 확인
    private boolean isValid(int candMask, int[] qMask, int[] ans) {
        for (int i = 0; i < qMask.length; i++) {
            if (Integer.bitCount(candMask & qMask[i]) != ans[i]) {
                return false;
            }
        }
        return true;
    }
}