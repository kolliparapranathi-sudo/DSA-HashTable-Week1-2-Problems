import java.util.*;

public class PlagiarismDetector {

    public static Set<String> extractNGrams(String text, int n) {

        String[] words = text.split(" ");
        Set<String> ngrams = new HashSet<>();

        for (int i = 0; i <= words.length - n; i++) {
            String gram = "";
            for (int j = 0; j < n; j++) {
                gram += words[i + j] + " ";
            }
            ngrams.add(gram.trim());
        }

        return ngrams;
    }

    public static void main(String[] args) {

        String doc1 = "java programming language is powerful";
        String doc2 = "programming language is powerful and popular";

        Set<String> grams1 = extractNGrams(doc1, 2);
        Set<String> grams2 = extractNGrams(doc2, 2);

        grams1.retainAll(grams2);

        System.out.println("Matching n-grams: " + grams1.size());
    }
}