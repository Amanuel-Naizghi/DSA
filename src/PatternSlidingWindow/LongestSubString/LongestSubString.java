package PatternSlidingWindow.LongestSubString;
//This method have n^2 time complexity where it simply solve it using bruteforce method
public class LongestSubString {
    public static int findLongestSubString(String str, int k){
        int longestSubString = 0;
        for(int i=0;i<str.length()-1;i++){
            int subStringSize = 1;
            int counter = k;
            String subChar = "";
            subChar = subChar.concat(String.valueOf(str.charAt(i)));
            for(int j=i+1;j<str.length();j++){
                char currentChar = str.charAt(j);
                subStringSize++;
//                System.out.println("Substring size is: "+subStringSize+" And i is :"+i+" And j is: "+j);
                if(currentChar != str.charAt(i) && !subChar.contains(String.valueOf(currentChar))){
                    counter--;
                    subChar = subChar.concat(String.valueOf(currentChar));
                }
                if(counter == 0) {
                    longestSubString = Math.max(longestSubString,subStringSize-1);//reducing substring by 1 b/c the last item doesn't full fill the requirement
                    break;
                }
            }
        }
        return longestSubString;
    }

    public static void main(String[] args) {
        int result = findLongestSubString("araaci",2);
        System.out.println(result);
        int result2 = findLongestSubString("araaci",1);
        System.out.println(result2);
        int result3 = findLongestSubString("cbbebi",3);
        System.out.println(result3);
    }
}
