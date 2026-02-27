import java.util.Arrays;

public class Stringrepetition {
    public static void main(String[] args) {
        String input = "programming";
        char[] chars = input.toCharArray();
        Arrays.sort(chars);
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < chars.length; i++) {
            if ((i == 0 || chars[i] != chars[i - 1]) && (i == chars.length - 1 || chars[i] != chars[i + 1])) {
                result.append(chars[i]);
            }
        }
        System.out.println("Non-repeated characters: " + result.toString());
    }
}
