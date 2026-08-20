import java.util.Arrays;
class Solution {
    static int[][] dg;
    
    public int dfs(int k, int now_val, boolean[] visited) {
        int check = now_val;
        // System.out.println(k +"___"+now_val+"__"+Arrays.toString(visited));
        
        
        for(int i=0; i<visited.length; i++){
            if(visited[i]){continue;} // 이미 방문
            else if(k >= dg[i][0]){ // 피로도 ㄱㅊ으면
                boolean[] tmp_vs = visited.clone();
                tmp_vs[i] = true;
                int tmp_val = dfs(k-dg[i][1], now_val+1, tmp_vs);
                if(check < tmp_val){
                    check = tmp_val;
                }
            }
        }
        // System.out.println(check);
        return check;
    }
    
    public int solution(int k, int[][] dungeons) {
        int answer = 0;
        dg = dungeons;
        
        for(int i =0; i<dg.length; i++){
            if(k >= dg[i][0]){ // 피로도 ㄱㅊ으면
                
                boolean[] vs = new boolean[dg.length];
                vs[i] = true;
                int check = dfs(k - dg[i][1], 1, vs);
                answer = check > answer ? check : answer;
            }
        }
        
//         for문 돌려
//             dfs 시작 리턴 dfs값
        
//         dfs 함수(now_val)
//             if 남은게 없으면 리턴
//             if 현재 남은 피로 할수 있는게 없으면 리턴
            
//                 int check = 나우 
//             남은게 있으면 
//                 for문 돌려서 
//                     dfs 재귀 
//                     if dfs값이 더 크면 check 변경
                        
//             return check
        
        return answer;
    }
}