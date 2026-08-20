import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
class Solution {
    
    static int[] numbers;
    static ArrayList<Integer> pr = new ArrayList<>(); // 세개의 조합으로 나오는 합의 리스트(중복 허용)
    
    public void dfs(int cnt,int now_idx, boolean[] visited ){ // 현재 몇개 조합인지, 현재 idx, 방문 
        
        if(cnt >=3){ // 숫자 세개 돌았을때 
            int n = 0;
            for(int i=0; i<visited.length; i++){ // visited 합치기
                if(visited[i]){ n+= numbers[i]; }
            }
            pr.add(n);
            return;
        }
        
        for(int idx = now_idx+1; idx < numbers.length; idx++){ //ex) 1 ->2,3,4 for
            
            boolean[] tmp_vs = visited.clone();
            tmp_vs[idx] = true;
            
            dfs(cnt+1, idx, tmp_vs);
        }
        
        
    }
    public int PrimeCnt(){
        int rs = 0;
        int max = Collections.max(pr);
        boolean[] bol_num = new boolean[max+1];
        
         // 에라토스테네스의 체
        for(int i=2; i<=(int)Math.sqrt(max); i++){ 
            for(int j=2; j*i < max+1; j++){
                bol_num[i*j] = true; // 배수면 true, 소수는 false
            }
        }
        
        bol_num[0] = true;
        bol_num[1] = true;

        
        for(int n : pr){
            if(!bol_num[n]){rs++;}
        }
        return rs;
        
    }
    
    
    public int solution(int[] nums) {
        numbers = nums.clone();

        for(int i=0; i<nums.length-2; i++){
            boolean[] visit = new boolean[nums.length];
            visit[i] = true;
            dfs(1,i,visit);
        }
        
        System.out.println(pr);
        return PrimeCnt();
    }
}