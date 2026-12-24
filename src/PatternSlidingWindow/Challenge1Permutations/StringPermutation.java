package PatternSlidingWindow.Challenge1Permutations;

import java.util.HashMap;
import java.util.Map;
//the time complexity of this algo is O(nxm) where n, m are the two hashmaps we used for comparison
//This problem is solved by storing pattern and string into two hashmaps where string hashmap only
//stores same size of the pattern if not it will shrink and at the end of every iteration it will
//compare both hashmaps. The key concept here is that inorder to find the permutation you don't need
//to compare every possibility instead if the items/characters b/n string and pattern are identical
//then they have the same permutation
public class StringPermutation {

    public static boolean findPermutation(String str, String pattern) {
        if(pattern.isEmpty()) return true;
        if(pattern.length() > str.length()) return false;

        int windowStart = 0;
        int windowSize = pattern.length();
        Map<Character, Integer> patternMap = new HashMap<>();
        Map<Character, Integer> windowMap = new HashMap<>();
        //putting all the values of pattern into hashmap
        for(char ch: pattern.toCharArray()) {
            patternMap.put(ch, patternMap.getOrDefault(ch,0)+1);
        }

        for(int windowEnd = 0; windowEnd < str.length();windowEnd++){
            char rightChar = str.charAt(windowEnd);
            windowMap.put(rightChar, windowMap.getOrDefault(rightChar,0)+1);
            //shrinking the window if window size is > the pattern
            if(windowEnd-windowStart+1 > windowSize){
                char leftChar = str.charAt(windowStart);

                windowMap.put(leftChar,windowMap.get(leftChar)-1);

                if(windowMap.get(leftChar) == 0) {
                    windowMap.remove(leftChar);
                }
                windowStart++;
            }
            //comparing the two hashmaps
            if(patternMap.equals(windowMap)){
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
