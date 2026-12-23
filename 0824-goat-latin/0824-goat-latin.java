class Solution {
    public String toGoatLatin(String sentence) {

        String[] words = sentence.split(" ");
        StringBuilder result = new StringBuilder();

        int count = 1;

        for (String word : words) {

            char ch = Character.toLowerCase(word.charAt(0));

            if ("aeiou".indexOf(ch) == -1) {
                word = word.substring(1) + word.charAt(0);
            }

            word += "ma";

            for (int i = 0; i < count; i++) {
                word += "a";
            }

            result.append(word);

            if (count < words.length) {
                result.append(" ");
            }

            count++;
        }

        return result.toString();
    }
}