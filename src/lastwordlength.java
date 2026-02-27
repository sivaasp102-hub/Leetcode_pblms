class lastwordlength{
    public static int len(String s) {
        s = s.stripTrailing();
        int length = 0;
        for (int i = s.length() - 1; i >= 0; i--) {
            if (s.charAt(i) == ' ') {
                 return length;
            }
            length++;
        }
        return length;
    }
    public static void main(String args[]){
        String s = "i love devi kali ";
        System.out.print(len(s));
    }
}