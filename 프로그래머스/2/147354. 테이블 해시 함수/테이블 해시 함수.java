import java.util.*;

class Solution {
    public int solution(int[][] data, int col, int row_begin, int row_end) {
        int answer = 0;
        
        Arrays.sort(data, (a, b) -> {
            if(a[col-1] == b[col-1]){
                return b[0] - a[0];
            }
            return a[col-1] - b[col-1];
        });
        
        // for(int i=0; i<data.length; i++){
        //     System.out.println(Arrays.toString(data[i]));
        // }
        
        for(int i=row_begin; i<= row_end; i++){
            int sum = 0;
            // System.out.println(Arrays.toString(data[i-1]) + " mod " + i);
            
            for(int j=0; j<data[0].length; j++){
                
                sum += data[i-1][j] % (i);
            }
            answer ^= sum;
        }
        return answer;
    }
}