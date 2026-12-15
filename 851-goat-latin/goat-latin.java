class Solution {
    public String toGoatLatin(String sentence) {

        String[] words = sentence.split(" ");
        StringBuilder result = new StringBuilder();

        int count = 1;

        for (String word : words) {

            char first = word.charAt(0);
            if (first == 'a' || first == 'e' || first == 'i' ||
                first == 'o' || first == 'u' ||
                first == 'A' || first == 'E' || first == 'I' ||
                first == 'O' || first == 'U') {

                result.append(word);
            } 
            else {
                result.append(word.substring(1));
                result.append(first);
            }

            result.append("ma");

            for (int i = 0; i < count; i++) {
                result.append('a');
            }
            result.append(" ");

            count++;
        }

        return result.toString().trim();
    }
}