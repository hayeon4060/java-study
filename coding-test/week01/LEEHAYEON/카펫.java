class Solution {
    public int[] solution(int brown, int yellow) {
        int[] answer = {0,0};
        int extent = brown+yellow;
        // a=가로, b=세로
        // a*b = brown+yellow;
        // a, b>=3
        // 가로 >= 세로
        for(int h=3; h<=extent; h++){
            // h==세로
            int w = extent/h;
            if(w != Math.ceil(w)){continue;}
            else if(h > w){continue;}
            if((h-2) * (w-2) != yellow){continue;}
            
                answer[1] = h; answer[0] = extent/h; break;
       
            
        }
    
        
        
        
        return answer;
    }
}