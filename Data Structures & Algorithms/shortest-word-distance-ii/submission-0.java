/*
{word : list(indexes)}

{practice : 0
makes: 1, 4
perfect: 2
coding: 3}

word1 = makes
word2 = coding

locations1 = map.get(word1)
locations2 = map.get(word2)


minDistance = 999999999999
i, j = 0

while (j < locations1.size() && i < locations2.size()){

    int currDistance = abs(locations1.get(j) - locations2.get(i))
    minDistance = min(currDistance, minDistance)


    if(locations1[j] <= locations2[i]){
    
    j++
    
    
    }

    else{
    i++;
    }
}

return minDistance
*/




class WordDistance {

    HashMap<String, List<Integer>> wordMap = new HashMap<>();

    public WordDistance(String[] wordsDict) {

        for(int i = 0 ; i < wordsDict.length; i++){

            String word = wordsDict[i];

            if(wordMap.containsKey(word)){
                List<Integer> locations = wordMap.get(word);
                locations.add(i);

            }

            else{
                List<Integer> locations = new ArrayList<>();
                locations.add(i);
                wordMap.put(word, locations);
            }
        }
    }
    
    public int shortest(String word1, String word2) {
        List<Integer> location1 = wordMap.get(word1);
        List<Integer> location2 = wordMap.get(word2);

        int shortestDistance = Integer.MAX_VALUE;

        int tracker1 = 0;
        int tracker2 = 0;

        while(tracker1 < location1.size() && tracker2 < location2.size()){
            int currDistance = Math.abs(location1.get(tracker1) - location2.get(tracker2));
            shortestDistance = Math.min(currDistance, shortestDistance);


            if(location1.get(tracker1) <= location2.get(tracker2)){
                
                tracker1++;

            }

            else{
                tracker2++;
            }
        }

        return shortestDistance;
    }
}

/**
 * Your WordDistance object will be instantiated and called as such:
 * WordDistance obj = new WordDistance(wordsDict);
 * int param_1 = obj.shortest(word1,word2);
 */
