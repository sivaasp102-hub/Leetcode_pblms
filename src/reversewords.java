public class reversewords{
    public static void main(String[] args) {
        String input = "this is             siva";

        String[] words = input.trim().split("\\s+");

        StringBuilder result = new StringBuilder();

        for (int i = words.length - 1; i >= 0; i--) {
            result.append(words[i]).append(" ");
        }

        System.out.println(result.toString().trim());
    }
}