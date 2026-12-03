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
