import java.util.*;

class Solution {
    public int[] solution(String[] genres, int[] plays) {
        ArrayList<Integer> answer = new ArrayList<>();

        HashMap<String, Integer> map = new HashMap<>();
        HashMap<String, ArrayList<Integer>> playMap = new HashMap<>();

        for (int i = 0; i < genres.length; i++) {
            String genre = genres[i];
            int play = plays[i];

            map.put(genre, map.getOrDefault(genre, 0) + play);

            if (!playMap.containsKey(genre))
                playMap.put(genre, new ArrayList<>());

            playMap.get(genre).add(i);
        }

        ArrayList<String> genreList = new ArrayList<>(map.keySet());

        genreList.sort((a, b) -> 
            Integer.compare(map.get(b), map.get(a))
        );

        for (ArrayList<Integer> list : playMap.values()) {
            list.sort((a, b) -> {
                if (plays[a] == plays[b])
                    return Integer.compare(a, b);

                return Integer.compare(plays[b], plays[a]);
            });
        }

        for (String genre : genreList) {
            ArrayList<Integer> list = playMap.get(genre);

            for (int i = 0; i < Math.min(2, list.size()); i++) {
                answer.add(list.get(i));
            }
        }

        return answer.stream().mapToInt(Integer::intValue).toArray();
    }
}