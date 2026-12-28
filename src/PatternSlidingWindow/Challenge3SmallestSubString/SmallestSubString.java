package PatternSlidingWindow.Challenge3SmallestSubString;

import java.util.HashMap;
import java.util.Map;

//Time complexity for this problem is O(n+m), where the pattern is stored in Hashmap
//it will reduce the frequency if the item is found on the iteration , if it reaches 0
//then matching counter will increase by one, and window shrinking is only done as long as matching
// is same as pattern size, if window is sliding and item was present on the previous window
//it will add 1 to the pattern frequency and if the item frequency become > 0 matched will reduce by one

public class SmallestSubString {

    public static String findSmallestSubString(String str, String pattern){

        if(pattern.length() > str.length() || pattern.isEmpty()) return "";

        int windowStart = 0;
        int matched = 0;
        int smallestLength = Integer.MAX_VALUE;
        int smallestStart = 0;
        Map<Character,Integer> characterFrequncyMap = new HashMap<>();
        //this for loop will store the items of the pattern with their respective frequencies
        for(char ch: pattern.toCharArray()){
            characterFrequncyMap.put(ch,characterFrequncyMap.getOrDefault(ch,0)+1);
        }

        for(int windowEnd = 0;windowEnd < str.length();windowEnd++) {
            char rightCharacter = str.charAt(windowEnd);

            if(characterFrequncyMap.containsKey(rightCharacter)){
                characterFrequncyMap.put(rightCharacter,characterFrequncyMap.get(rightCharacter)-1);
                if(characterFrequncyMap.get(rightCharacter) == 0){
                    matched++;
                }
            }
            //Window shrinking happens inhere when the match count > the size of the hashmap
            while(matched == characterFrequncyMap.size()){
                if(smallestLength > windowEnd-windowStart+1){
                    smallestLength = windowEnd-windowStart+1;
                    smallestStart = windowStart;
                }
                char leftCharacter = str.charAt(windowStart);
                //While shrinking the window size if the previous window contains item of the pattern it will update it
                if(characterFrequncyMap.containsKey(leftCharacter)){
                    characterFrequncyMap.put(leftCharacter,characterFrequncyMap.get(leftCharacter)+1);
                    if(characterFrequncyMap.get(leftCharacter) > 0) {
                        matched--;
                    }
                }

                windowStart++;
            }
        }

        return (smallestLength == Integer.MAX_VALUE)? "": str.substring(smallestStart,smallestStart+smallestLength);
    }

    public static void main(String[] args) {
        String result1 = findSmallestSubString("aabdec", "abc");
        System.out.println(result1);
        String result2 = findSmallestSubString("abdabca", "abc");
        System.out.println(result2);
        String result3 = findSmallestSubString("adcad", "abc");
        System.out.println(result3);
    }
}
