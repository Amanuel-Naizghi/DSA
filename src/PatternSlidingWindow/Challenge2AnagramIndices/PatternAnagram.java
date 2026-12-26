package PatternSlidingWindow.Challenge2AnagramIndices;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

//the time complexity of this algo is O(n+m) where n is the hashmap and m is the matched counter
//This method only uses one hashmap that stores the pattern and if item/char belongs in that hashmap
//it will decrease its value in the hashmap by 1 and if its 0 matched counter will increase by one
// on the other side if window size is > the pattern then it will reverse the changes happened on the pattern
//hashmap, alongside that if the size of hashmap is same as the match counter it will add window start value
//into the array list which is the result that we are expecting to be returned at the end
public class PatternAnagram {

    public static List<Integer> findPatternIndex(String str, String pattern) {
        int windowStart = 0;
        int matched = 0;
        List<Integer> resultIndices = new ArrayList<>();
        Map<Character,Integer> characterFrequency = new HashMap<>();

        if(pattern.isEmpty()|| pattern.length() > str.length()){
            return resultIndices;
        }

        for(char ch:pattern.toCharArray()){
            characterFrequency.put(ch,characterFrequency.getOrDefault(ch,0)+1);
        }

        for(int windowEnd=0; windowEnd<str.length(); windowEnd++) {
            char rightCharacter = str.charAt(windowEnd);

            if(characterFrequency.containsKey(rightCharacter)){
                characterFrequency.put(rightCharacter,characterFrequency.get(rightCharacter)-1);

                if(characterFrequency.get(rightCharacter) == 0) {
                    matched++;
                }
            }

            if(windowEnd-windowStart+1 > pattern.length()) {
                char leftCharacter = str.charAt(windowStart);

                if(characterFrequency.containsKey(leftCharacter)){
                    if(characterFrequency.get(leftCharacter) == 0) {
                        matched--;
                    }
                    characterFrequency.put(leftCharacter,characterFrequency.get(leftCharacter)+1);
                }

                windowStart++;
            }

            if(matched == characterFrequency.size()){
                resultIndices.add(windowStart);
            }
        }


        return resultIndices;
    }

    public static void main(String[] args) {
        List<Integer> result1 = findPatternIndex("ppqp", "pq");
        System.out.println(result1);
        List<Integer> result2 = findPatternIndex("abbcabc", "abc");
        System.out.println(result2);

    }
}
