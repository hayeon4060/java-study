import java.util.Queue;
import java.util.LinkedList;
import java.util.Collection;
import java.util.Arrays;
class Solution {
    static int[][] origin_m;
    static int[][] dist_m;
    static int[] addx = new int[] {-1, 0, 0, 1};
    static int[] addy = new int[] {0, 1, -1, 0};
    static int w;
    static int h;
    
    public void bfs() {
        
        Queue<int[]> q = new LinkedList<>(); 
        // 큐에.. 현위치, 움직임 값 [y, x, mv]
        q.add(new int[] {0,0,1});
        while(!q.isEmpty() ){ // 스택 없을때 까지, 
            int[] now_v = q.poll(); // 꺼내기
            
            for(int i=0; i<4; i++){
                int mv_y = now_v[0] + addy[i];
                int mv_x = now_v[1] + addx[i];
                
                if(mv_y ==0 && mv_x ==0){continue;}
                if(mv_y <0 ||mv_y >= h || mv_x <0 ||mv_x >= w ){continue;} // 맵 벗어남
                if(origin_m[mv_y][mv_x] == 0){continue;} // 벽이면 패스
                
                // 이미 간적 있는데, 크면?
                if(dist_m[mv_y][mv_x] !=0 && dist_m[mv_y][mv_x] <= now_v[2]+1){continue;} 
                else{
                    dist_m[mv_y][mv_x] = now_v[2]+1;
                    q.add(new int[]{mv_y, mv_x,now_v[2]+1 });
                }
            }
            
            
        }
        
    }
    public int solution(int[][] maps) {
        origin_m = maps.clone();
        w =  maps[0].length;
        h = maps.length;
        dist_m = new int[h][w];
        bfs();
        
        int answer = dist_m[h-1][w-1];
        // if(answer == 0){answer = -1;}
        
        return answer == 0 ? -1 : answer;
    }
}