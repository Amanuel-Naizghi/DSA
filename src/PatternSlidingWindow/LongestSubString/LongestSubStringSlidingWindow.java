package PatternSlidingWindow.LongestSubString;

import java.util.HashMap;
import java.util.Map;

//The time complexity for this algo is n where it is able to solve it using sliding windows
//The core idea is storing characters in hashmap with their respective count and when the
//number of items in the hashmap become > k then it will enter the while loop so that the window
//will slide till length of the hashmap is < k
public class LongestSubStringSlidingWindow {
    public static int findLongestSubString(String str,int k){
        if (str == null ||  str.length() < k) {
            throw new IllegalArgumentException();
        }

        int maxLength = 0, windowStart = 0;
        Map<Character, Integer> charFrequencyMap = new HashMap<>();

        for(int windowEnd = 0;windowEnd < str.length();windowEnd++) {
            char rightChar = str.charAt(windowEnd);
            //Adding character to the hashmap with its respective count
            charFrequencyMap.put(rightChar, charFrequencyMap.getOrDefault(rightChar,0)+1);
            //window shifting/shrinking happens here when hashmap size is > k
            while (charFrequencyMap.size() > k) {
                char leftChar = str.charAt(windowStart);
                charFrequencyMap.put(leftChar, charFrequencyMap.get(leftChar) - 1);

                if (charFrequencyMap.get(leftChar) == 0) {
                    charFrequencyMap.remove(leftChar);
                }
                windowStart++;
            }

            maxLength = Math.max(maxLength, windowEnd - windowStart + 1);
        }

        return maxLength;
    }

    public static void main(String[] args) {
        int result = findLongestSubString("araaci",2);
        System.out.println(result);
        int result2 = findLongestSubString("araaci",1);
        System.out.println(result2);
        int result3 = findLongestSubString("cbbebi",3);
        System.out.println(result3);
        int result4 = findLongestSubString("aaaa",2);
        System.out.println(result4);
    }
}
