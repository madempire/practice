import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Practice {
    public static void main(String[] args) {
        // duplicateCharsCount("masmasajbsdj");
        // isPalindrome("maM");
        // findPermutation("ABC");
        // isAnagram("sas", "ass");
        // System.out.println(compressString("aaabb"));
        System.out.println(longesString("sadasdasdbgdjeutyriklmsss"));
    }

    private static void duplicateCharsCount(String str){
        if (str == null || str.length() == 0 ) {
            return;
        } else {
            Map<Character,Integer> charCount = new HashMap<>();
            char[] chars = str.toCharArray();
            for (char c : chars) {
                charCount.put(c, charCount.getOrDefault(c, 0)+1);
            }
            System.out.println(charCount);
            charCount.entrySet().stream().filter(e -> e.getValue()>1).forEach(e -> System.out.println(e.getKey()+" "+e.getValue()));
            charCount.entrySet().stream().sorted(Map.Entry.<Character,Integer>comparingByValue().reversed()).limit(1).forEach(e -> System.out.println(e.getKey().hashCode()+" "+e.getValue()));
            Map<Character,Integer> simple = charCount.entrySet().stream().sorted(Map.Entry.<Character,Integer>comparingByValue().reversed()).limit(1).collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
            System.out.println(charCount.entrySet().stream().max(Map.Entry.<Character,Integer>comparingByValue()).get()); 
            // System.out.println(simple);
             
        }
    }

    private static void isPalindrome(String str){ 
        String strL = str.toLowerCase().replaceAll("[^a-zA-Z0-9\\s]", "");
        String reverse = new StringBuilder(strL).reverse().toString();
        if (strL.equals(reverse)) {
            System.out.println("it's palindrome");
        } else {
            System.out.println("it's not palindrome");
        }
    }

    private static void findPermutation(String str){
        List<String> permutations =  new ArrayList<>();
        generatePermutations("",str,permutations);
        System.out.println(permutations);
        System.out.println("Total num of permutations: "+permutations.size());
    }

    private static void generatePermutations(String prefix, String rem, List<String> result) {
        if(rem.length()==0){
            result.add(prefix);
        } else {
            for (int i = 0; i < rem.length(); i++) {
                String newPrefix = prefix + rem.charAt(i);
                String newRem = rem.substring(0, i) + rem.substring(i+1);
                generatePermutations(newPrefix, newRem, result);
            }
        }
    }

    private static void isAnagram(String str1, String str2){
        if(str1.length() != str1.length()){
            System.out.println("its not anagram");
        } else {
            char[] chars1 = str1.toLowerCase().replaceAll("[^a-zA-Z0-9\\s]", " ").toCharArray();
            char[] chars2 = str2.toLowerCase().replaceAll("[^a-zA-Z0-9\\s]", " ").toCharArray();
            Arrays.sort(chars1);
            Arrays.sort(chars2);
            System.out.println("is anagram: "+Arrays.equals(chars1, chars2));
        }
    }

    private static String compressString(String str){
        if (str ==  null || str.length()<=1) {
            return str;
        }
        StringBuilder compressed = new StringBuilder();
        int count=1;
        for (int i = 1; i < str.length(); i++) {
            if(str.charAt(i)==str.charAt(i-1)){
                count++;
            } else {
                compressed.append(str.charAt(i-1)).append(count);
                count = 1;
            }
        }
        compressed.append(str.charAt(str.length()-1)).append(count);
        return compressed.length() < str.length() ? compressed.toString() : str ;
    }
    // private static String longestSubString(String str){
    //     if(str == null || str.length()<=1){
    //         return str;
    //     }
    //     int maxLength = 0;
    //     int start = 0;
    //     int maxStart = 0;
    //     Map<Character,Integer> charIndexMap =  new HashMap<>();
    //     for (int end = 0; end < str.length(); end++) {
    //         char currentChar = str.charAt(end);
    //         if(charIndexMap.containsKey(currentChar)){
    //             start = Math.max(start, charIndexMap.get(currentChar)+1);
    //         }
    //         charIndexMap.put(currentChar,end);
    //         if(end-start+1>maxLength){
    //             maxLength = end-start+1;
    //             maxStart = start;
    //         }
    //     }
    //     return str.substring(maxStart, maxStart+maxLength);
    // }

    private static String longesString(String str){
        if(str == null || str.length()<=1){
            return str;
        }
        int maxLength = 0;
        int start = 0;
        int maxStart = 0;
        Map<Character,Integer> charIndexMap = new HashMap<>();
        for (int end = 0; end < str.length(); end++) {
            char currentChar = str.charAt(end);
            if (charIndexMap.containsKey(currentChar)) {
                start = Math.max(start, charIndexMap.get(currentChar)+1);
            }
            charIndexMap.put(currentChar,end);
            if(end-start+1>maxLength){
                maxLength = end-start+1;
                maxStart = start;
            }
        }
        return str.substring(maxStart, maxStart+maxLength);
    }
}
    

