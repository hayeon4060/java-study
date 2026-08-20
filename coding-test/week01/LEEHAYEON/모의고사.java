import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;
class Solution {
    public int[] solution(int[] answers) {
        
        int[] answer = {0,0,0};
        int [][] person={
            {1, 2, 3, 4, 5}, //...
            {2, 1, 2, 3, 2, 4, 2, 5}, //...
            {3, 3, 1, 1, 2, 2, 4, 4, 5, 5} //...
        };
        
        int[] ans_len = {5, 8, 10};
        int max = 0;
        
        for(int problem_num = 0; problem_num<answers.length; problem_num++) {
            
            for(int ps=0; ps<3; ps++){
                
                int where = problem_num % ans_len[ps]; // 문제번호 % 각정답길이
                if(answers[problem_num] == person[ps][where]){
                    answer[ps]++;
                    if(max < answer[ps]){max = answer[ps];};
                }
            }
        }
        
        List <Integer> rs = new ArrayList<>(); 
        for (int i = 0; i < answer.length; i++) {
            System.out.println(answer[i]);
            if(answer[i] == max) {rs.add(i+1);}
        }
        return rs.stream()
            .mapToInt(Integer::intValue)
            .toArray();
    }
}