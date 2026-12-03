/*
digit = "3 4"
letter_combos = "def ghi"

- create mapping of digits to letter combos
- iterate through lidigit string, get each letter combo via map



*/



class Solution {
    public List<String> letterCombinations(String digits) {
        List<String> ans = new ArrayList<>();
        if (digits.isEmpty()){
            return ans;
        }

        ans.add("");

        Map<Character, String> LETTERS = Map.of(
        '2', "abc",
        '3', "def",
        '4', "ghi",
        '5', "jkl",
        '6', "mno",
        '7', "pqrs",
        '8', "tuv",
        '9', "wxyz");
        
        for(char digit : digits.toCharArray()){
            System.out.println(digit);
            String letter_combos = LETTERS.get(digit);
            System.out.println(letter_combos);

            List<String> tempCombos = new ArrayList<>();


            for(String existingCombo : ans){

                for(char letter: letter_combos.toCharArray()){
                    tempCombos.add(existingCombo + letter);
                }
            }


            ans = tempCombos;
        }

        return ans;        
    }
}
