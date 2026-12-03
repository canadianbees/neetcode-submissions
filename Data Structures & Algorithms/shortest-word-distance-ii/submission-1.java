class WordDistance {

    HashMap<String, List<Integer>> wordMap = new HashMap<>();

    public WordDistance(String[] wordsDict) {

        for(int i = 0; i < wordsDict.length; i++){
            String word = wordsDict[i];

            if(wordMap.containsKey(word)){
                List<Integer> locations = wordMap.get(word);
                locations.add(i);
                wordMap.put(word,locations);
            }

            else{
                List<Integer> locations = new ArrayList<>();
                locations.add(i);
                wordMap.put(word,locations);
            }
        }
    }
    
    public int shortest(String word1, String word2) {

        List<Integer> locations1 = wordMap.get(word1);
        List<Integer> locations2 = wordMap.get(word2);

        int minDistance = Integer.MAX_VALUE;

        int pointer1 = 0;
        int pointer2 = 0;


        while(pointer1 < locations1.size() && pointer2 < locations2.size()){

            int distance1 = locations1.get(pointer1);
            int distance2 = locations2.get(pointer2);

            int currentDistance = Math.abs(distance1 - distance2);
            minDistance = Math.min(currentDistance, minDistance);


            if(distance1 <= distance2){
                pointer1++;
            }

            else{
                pointer2++;
            }
        }


    return minDistance;
        
    }
}

/**
 * Your WordDistance object will be instantiated and called as such:
 * WordDistance obj = new WordDistance(wordsDict);
 * int param_1 = obj.shortest(word1,word2);
 */
