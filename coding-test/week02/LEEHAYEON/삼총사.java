class Solution {
    static int[] nb;
    public int solution(int[] number) {
        nb = number.clone();
        int answer = 0;
        
        for(int i=0; i<number.length; i++){
            answer += dfs(0, number[i], i, Integer.toString(nb[i]) ) ;
        }
        
        
        return answer;
    }
    
    public int dfs(int num, int now_sum, int now_idx, String check){
        if(num == 2) {
            // System.out.println(num +"__"+ now_sum+"__"+ now_idx+">>>>>"+check);
                
            return now_sum == 0 ? 1 : 0;
        }
        int tmp = 0;
        
        for(int idx = now_idx+1; idx<nb.length; idx++){
            
            tmp+=dfs(num+1, now_sum + nb[idx], idx, check+"_"+nb[idx]);
        }
        return tmp;
        
        
    }
}