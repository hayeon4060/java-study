import java.util.LinkedList;
import java.util.Queue;
class Solution {
    
    public int solution(int n, int[][] computers) {
        int answer = 0;      
        boolean[] vs = new boolean[n];
        
        for(int i=0; i< n; i++){ // 1 찾아서 q넣고 while 시작 
            for(int j=0; j<n; j++){
                if(i==j){computers[i][j] = 0; continue;}
                
                if(computers[i][j] == 0){continue;}
                
                Queue<Integer> q = new LinkedList<>();
                q.offer(i); // st 
                vs[i] = true;
                
                while(!q.isEmpty()){
                    int now_p = q.poll();
                    for(int tmp=0; tmp<n; tmp++){
                        if(now_p == tmp){continue;} // 본인이라서 건너뛰어야지
                        else if(computers[now_p][tmp] ==1){
                            // System.out.println(tmp);
                            q.add(tmp); 
                            computers[now_p][tmp] = 0; 
                            computers[tmp][now_p] = 0;
                            
                            vs[tmp] = true;
                        }
                    }
                    
                }
                answer++;
                
                
                
            }
            
        
        }
        // System.out.println("==================");
        for(boolean ch : vs){
            // System.out.println(ch);
            if(ch == false){answer++;}
        }
        
        return answer;
    }
}