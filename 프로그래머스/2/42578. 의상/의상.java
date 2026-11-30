import java.util.*;

class Solution {
    public int solution(String[][] clothes) {
        int answer = 0;
        
        HashMap<String, Integer> map = new HashMap<>();
        
        for(String[] cloth : clothes){
            map.put(cloth[1], map.getOrDefault(cloth[1], 0) + 1);
            
        }
        answer = 1;
        for(Integer value : map.values()){
            answer *= (value+1);
            System.out.println(value);
        }
        return answer-1;
    }
}