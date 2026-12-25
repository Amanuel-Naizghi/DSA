package PatternSlidingWindow.Challenge1Permutations;

import java.util.HashMap;
import java.util.Map;
//the time complexity of this algo is O(n+m) where n is the hashmap and m is the matched counter
//This method only uses one hashmap that stores the pattern and if item/char belongs in that hashmap
//it will decrease its value in the hashmap by 1 and if its 0 matched counter will increase by one
// on the other side if window size is > the pattern then it will reverse the changes happened on the pattern
//hashmap
public class StringPermutationOptimized {
    public static boolean findPermutation(String str, String pattern) {
        if(pattern.isEmpty()) return true;
        if(pattern.length() > str.length()) return false;

        int windowStart = 0;
        int matched = 0;
        Map<Character,Integer> frequencyMap = new HashMap<>();

        for(char ch: pattern.toCharArray()){
            frequencyMap.put(ch,frequencyMap.getOrDefault(ch,0)+1);
        }

        for(int windowEnd = 0;windowEnd < str.length();windowEnd++) {
            char rightChar = str.charAt(windowEnd);

            if(frequencyMap.containsKey(rightChar)){
                frequencyMap.put(rightChar,frequencyMap.get(rightChar)-1);

                if(frequencyMap.get(rightChar) == 0){
                    matched++;
                }
            }
            //Shrinking the window if window size is > pattern size
            if(windowEnd-windowStart+1>pattern.length()){
                char leftChar = str.charAt(windowStart);
                //we are reversing the changes we made after expanding the window
                if(frequencyMap.containsKey(leftChar)){
                    if(frequencyMap.get(leftChar) == 0) {
                        matched--;
                    }

                    frequencyMap.put(leftChar,frequencyMap.get(leftChar)+1);
                }

                windowStart++;
            }

            if(matched == frequencyMap.size()){
                return true;
            }

        }


        return false;
    }

    public static void main(String[] args) {
        boolean result1 = findPermutation("oidbcaf","abc");
        System.out.println(result1);
        boolean result2 = findPermutation("odicf","dc");
        System.out.println(result2);
        boolean result3 = findPermutation("bcdxabcdy","bcdyabcdx");
        System.out.println(result3);
        boolean result4 = findPermutation("aaacb","abc");
        System.out.println(result4);
    }
}
