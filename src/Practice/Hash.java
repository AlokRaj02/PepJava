import java.util.HashMap;
class Alok {
    public static void main(String[] args) {
        String str = "we are java students from java batch studying java full stack by a java mentor";

        String[] words = str.split(" ");

        HashMap<String, Integer> wordCount = new HashMap<>();

        for (String word : words) {
            if(wordCount.containsKey(word)) {
                wordCount.put(word, wordCount.get(word) + 1);
            } else {
                wordCount.put(word, 1);
            }
        }
        System.out.println(wordCount);
    }
}