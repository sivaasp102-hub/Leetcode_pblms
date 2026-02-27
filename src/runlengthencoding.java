import java.util.*;

class runlengthencoding {
    public static void main(String args[]) {
        String str = "aabcccccaaa";
        int len[] = new int[str.length()];
        boolean[] visited = new boolean[str.length()];
        int n = str.length();
        int count;

        for (int i = 0; i < n; i++) {
            if (visited[i]) continue;
            count = 1;
            for (int j = i + 1; j < n; j++) {
                if (str.charAt(i) == str.charAt(j)) {
                    count++;
                    visited[j] = true;
                } else {
                    break;
                }
            }
            len[i] = count; // assign only once after final count is known
        }

        for (int i = 0; i < n; ) {
            if (len[i] > 0) {
                System.out.print(str.charAt(i) + "" + len[i]);
                i += len[i];
            } else {
                i++;
            }
        }
    }
}
