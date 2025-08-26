import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class StringOperations {
    public static void main(String[] args) {
        // recursiveWay("Mad");
        // reversStringUSB("Mad");
        // charArrayRvrsStr("Mad");
        //duplicateCharsCount("Mam");
        //isPalindrome("MA M");
        //
        //findPermutation("ABC");
        // isAnagram("ABC","aav");
        // System.out.println(stringCompression("aaabb"));
        System.out.println(longestSubString("adgbjksdbkajbsdiuabdubj"));
    }
    private static String longestSubString(String str) {
        if (str == null || str.length() == 0) {
            return "";
        }
        int maxLength = 0;
        int start = 0; 
        int maxStart = 0;
        Map<Character, Integer> charIndexMap = new HashMap<>();
        for (int end = 0; end < str.length(); end++) {
            char currentChar = str.charAt(end);

            if (charIndexMap.containsKey(currentChar)) {
                start = Math.max(start , charIndexMap.get(currentChar)+1);
            }
            charIndexMap.put(currentChar,end);
            if (end-start+1>maxLength) {
                maxLength = end-start+1;
                maxStart = start;
            }
        } 
        return str.substring(maxStart, maxStart+maxLength);
    }
    private static void isAnagram(String str, String str2) {
       if(str.length()!=str2.length()){
        System.out.println("Not anagram");
        return;
       }
       char[] chArray1 = str.toLowerCase().toCharArray();
       char[] chArray2 = str2.toLowerCase().toCharArray();

       Arrays.sort(chArray1);
       Arrays.sort(chArray2);

       System.out.println("is Anagram : "+Arrays.equals(chArray1, chArray2));
    }
    private static void reversStringUSB(String str){
        System.out.println("Original String "+str);
        String reversedStr = new StringBuffer(str).reverse().toString();
        System.out.println("reversed String "+reversedStr);
    }

    private static void recursiveWay(String str){
        System.out.println("Original String "+str);
        System.out.println("Reverse String (recursive) "+recursiveReverse(str));
    }
    private static String recursiveReverse(String str) {
        if(str == null || str.length() <=1)
            return str;
        return recursiveReverse(str.substring(1))+str.charAt(0);
    }
    private static void charArrayRvrsStr(String str){
        System.out.println("Original String "+str);
        char[] chars = str.toCharArray();
        String rvsStr = "";
        for (int i = chars.length-1; i >= 0 ; i--) {
            rvsStr += chars[i];
        }
        System.out.println("Reversed str "+rvsStr);
    }
    // Find duplicate chars
    private static void duplicateCharsCount(String str){
        Map<Character, Integer> duplicateChars = new HashMap<>();
        for(char c:str.toLowerCase().toCharArray()){
            duplicateChars.put(c, duplicateChars.getOrDefault(c,0)+1);
        }
        System.out.println(duplicateChars);
        duplicateChars.entrySet().stream().filter(e -> e.getValue() >1).forEach(e -> System.out.println(e.getKey()+" "+e.getValue()));
    }
    // is String is palindrome
    private static void isPalindrome(String str){
        String cleaned = str.toLowerCase().trim().replaceAll("[^a-zA-Z0-9\\s]","");
        System.out.println(str);
        System.out.println(cleaned);
        String reversed = new StringBuilder(cleaned).reverse().toString();
        if(cleaned.equals(reversed)){
            System.out.println("its is palindrome");
        } else {
            System.out.println("its is not palindrome");
        }

    }

    private static void findPermutation(String str){
        System.out.println("Permutation of "+str+" is : ");
        List<String> permutations = new ArrayList<>();
        generatePermutations("",str,permutations);
        System.out.println(permutations);
        System.out.println(permutations.size());
    }
    private static void generatePermutations(String prefix, String remaining, List<String> result) {
        if(remaining.length()==0){
            result.add(prefix);
        } else {
            for (int i = 0; i < remaining.length(); i++) {
                String newPrefix = prefix + remaining.charAt(i);
                String newRem = remaining.substring(0, i)+remaining.substring(i+1);
                generatePermutations(newPrefix, newRem, result);
            }
        }
    }
    // aaabbc -> a3b2c
    private static String stringCompression(String str){
        if (str == null || str.length()  <=1 ) {
            return str;
        }
        StringBuilder compressed = new StringBuilder();
        int count = 1;
        for (int i = 1; i < str.length(); i++) {
            if (str.charAt(i)==str.charAt(i-1)) {
                count++;
            } else {
                compressed.append(str.charAt(i-1)).append(count);
                count = 1;
            }

        }
        compressed.append(str.charAt(str.length()-1)).append(count);
        return compressed.length() <  str.length() ? compressed.toString() : str;
    }     
}
