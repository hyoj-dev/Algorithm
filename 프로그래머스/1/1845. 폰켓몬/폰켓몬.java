import java.util.*;

class Solution {
    public int solution(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();
        
        for(int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        
        int limit = nums.length / 2;
        int answer = 0;
        HashSet<Integer> selected = new HashSet<>();
        
        for(int key : map.keySet()) {
            if(map.get(key) >= 1 && !selected.contains(key)) {
                if(limit > answer) {
                    answer++;
                    map.put(key, map.get(key) - 1);
                    selected.add(key);   
                }
            }
        }
        
        return answer;
    }
}