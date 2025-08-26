import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class FileOps {
    public static void main(String[] args) {
        wordCount("example.txt");
        frequentWords("example.txt");
    }

    public static Map<String,Integer> wordCount(String fileName){
        String line;
        int totalLine=0;
        int totalWord=0;
        try(BufferedReader reader = new BufferedReader(new FileReader("example.txt"))){
            Map<String,Integer> wordCount = new HashMap<>();
            while ((line=reader.readLine())!=null) {
                totalLine++;
                String[] words = line.toLowerCase().replaceAll("[^a-zA-Z0-9\\s']", " ")
                .split("\\s+");
                
                for(String word:words){
                    totalWord++;
                    wordCount.put(word, wordCount.getOrDefault(word, 0)+1);
                }
            }
            System.out.println("Total word count in file : example.txt");
            System.out.println(wordCount);
            return wordCount;
        } catch(IOException e){
            e.printStackTrace();
        }
        return null;
    }
    public static void frequentWords(String fileName){
        Map<String,Integer> wordCount = wordCount(fileName);
        Map.Entry<String, Integer> frequentWord = wordCount.entrySet().stream()
                                                  .max(Map.Entry.comparingByValue())
                                                  .orElse(null);
        System.out.println(frequentWord);
        System.out.println("Print top 10 frequent words in the file");
        wordCount.entrySet().stream().sorted(Map.Entry.<String,Integer>comparingByValue().reversed())
        .limit(10)
        .forEach(e -> System.out.println(e.getKey()+" "+e.getValue()));
    }

    // private static
}
