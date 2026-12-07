import java.util.*;

class Solution {
    private static final int[] DR = {-1,1,0,0};
    private static final int[] DC = {0,0,-1,1};
    
    public int solution(String[] storage, String[] requests){
        int n = storage.length;
        int m = storage[0].length();
        
        // 창고 외부를 표현하기 위해 상하좌우 1칸씩 패딩 추가 
        char[][] grid = new char[n+2][m+2];
        for(int r=0; r<n; r++){
            for(int c=0; c<m; c++){
                grid[r+1][c+1] = storage[r].charAt(c);
            }
        }
        
        for(String req : requests){
            char target = req.charAt(0);
            if(req.length()==2){
                removeByCrane(grid, n, m, target);
            } else {
                removeByForklift(grid, n, m, target);
            }
        }
        
        int answer = 0;
        for(int r = 1; r<=n; r++){
            for(int c =1; c<=m; c++){
                if(grid[r][c] != '\0'){
                    answer++;
                }
            }
        }
        return answer;
        
    }
    
    // 크레인: 창고 전체에서 해당 종류의 컨테이너를 모두 제거
    private void removeByCrane(char[][] grid, int n, int m, char target){
        for(int r=1; r<=n; r++){
            for(int c=1; c<=m; c++){
                if(grid[r][c] == target){
                    grid[r][c] = '\0';
                }
            }
        }
    }
    
    // 지게차: (0,0)에서 BFS로 외부와 연결된 빈 공간만 탐색해 맞닿은 target 제거
    private void removeByForklift(char[][] grid, int n, int m, char target){
        boolean[][] visited = new boolean[n+2][m+2];
        Queue<int[]>queue = new ArrayDeque<>();
        List<int[]>toRemove = new ArrayList<>();
        
        queue.offer(new int[]{0,0});
        visited[0][0] = true;
        
        while(!queue.isEmpty()) {
            int[] cur = queue.poll();
            int r = cur[0];
            int c = cur[1];
            
            for(int d = 0; d<4; d++){
                int nr = r + DR[d];
                int nc = c + DC[d];
                
                if(nr<0 || nr>= n+2 || nc<0 || nc>=m+2 || visited[nr][nc]){
                    continue;
                }
                
                visited[nr][nc] = true;
                
                if(grid[nr][nc] == '\0'){
                    // 외부와 연결된 빈 공간이면 계속 탐색
                    queue.offer(new int[]{nr, nc});
                } else if (grid[nr][nc] == target){
                    // 이번 요청 시점에 접근 가능한 컨테이너 기록 (큐에는 넣지 않음)
                    toRemove.add(new int[]{nr,nc});
                }
            }
        }
        
        for(int[] pos : toRemove){
            grid[pos[0]][pos[1]] = '\0';
        }
    }
}