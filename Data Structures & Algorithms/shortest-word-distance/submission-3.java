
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

class Solution {
    public int shortestDistance(String[] wordsDict, String word1, String word2) {

        HashMap<String, List<Integer>> wordMap = new HashMap<>();

        for(int index = 0; index < wordsDict.length; index++){
            String wordStr = wordsDict[index];
            
            if(wordMap.containsKey(wordStr)){
                List<Integer> distances = wordMap.get(wordStr);
                distances.add(index);
            }

            else{
            List<Integer> distances = new ArrayList<>();
            distances.add(index);
            wordMap.put(wordStr, distances);
            }
            
        }

        List<Integer> distance1 = wordMap.get(word1);
        List<Integer> distance2 = wordMap.get(word2);

        int minDistance = Integer.MAX_VALUE;

        int pointer1 = 0;
        int pointer2 = 0;

        while(pointer1 < distance1.size() && pointer2 < distance2.size()){

            int currentDistance = Math.abs(distance1.get(pointer1) - distance2.get(pointer2));
            minDistance = Math.min(minDistance, currentDistance);

            if(distance1.get(pointer1) <= distance2.get(pointer2)){
                pointer1++;
            }
            else{
                pointer2++;
            }
        }

        return minDistance;
    }
}
