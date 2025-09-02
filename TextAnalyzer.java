import java.io.*;
import java.util.*;

public class TextAnalyzer{
    private static int wordsCount = 0;
    private static String countOfWords[];

    private static final List<String> pronouns = Arrays.asList("he", "she", "it", "that", "this", "we");
    private static final List<String> conjunctions = Arrays.asList("and", "or", "but");
    private static final List<String> prepositions = Arrays.asList("in", "on", "by", "as", "at", "is", "was");
    private static final List<String> articles = Arrays.asList("the", "a", "an");

    private static final HashMap<String, Integer> frequencyString = new HashMap<>();

    public static void main(String []args){
        String data = TextAnalyzer.getDataFromFile();

        wordsCount = TextAnalyzer.countingWords(data);
        TextAnalyzer.findTop5Words();
        TextAnalyzer.findUniqueWords();
    }

    private static int countingWords(String data){
        countOfWords = data.trim().toLowerCase().split("\\s+");
        System.out.println("Total Count of Words in the file are "+ countOfWords.length);
        return countOfWords.length;
    }

    private static String getDataFromFile(){
        String reading;
        String totalOutput = "";
        try(BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream("C:\\Users\\pako0122\\Desktop\\Pavan\\OfficialPersonalDocuments\\moby.txt")))){
            while((reading = br.readLine()) != null){
                totalOutput = reading;
            }
        }
        catch(IOException io){
            System.out.println("There is a error while opening/reading your file");
            io.printStackTrace();
        }

        return totalOutput;
    }

    private static void findTop5Words(){
        for(String word: countOfWords){
            frequencyString.put(word, frequencyString.getOrDefault(word, 0)+1);
        }

        List<String> top5Words = frequencyString.entrySet().stream()
                                .filter(entry -> !pronouns.contains(entry.getKey()))
                                .filter(entry -> !conjunctions.contains(entry.getKey()))
                                .filter(entry -> !prepositions.contains(entry.getKey()))
                                .filter(entry -> !articles.contains(entry.getKey()))
                                .sorted((a1, a2) -> a2.getValue().compareTo(a1.getValue()))
                                .limit(5)
                                .map(entry -> entry.getKey())
                                .toList();

        System.out.println("Top 5 words of occurance :");
        top5Words.forEach(System.out::println);
    }

    private static void findUniqueWords(){
        List<String> uniqueWords = frequencyString.entrySet().stream()
            .filter(entry -> !pronouns.contains(entry.getKey()))
            .filter(entry -> !conjunctions.contains(entry.getKey()))
            .filter(entry -> !prepositions.contains(entry.getKey()))
            .filter(entry -> !articles.contains(entry.getKey()))
            .filter(entry -> entry.getValue()==1)
            .sorted(entry.getKey())
            .map(entry -> entry.getKey())
            .toList();

        System.out.println("Unique words :");
            uniqueWords.forEach(System.out::println);
    }
}