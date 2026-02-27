class StringRotation{
    public static void main(String args[]){
        String a = "abcde";
        String g = "kcdea";

        boolean isrotation = (a.length() == g.length()) && ((a+a).contains(g));

        System.out.print(isrotation);

    }
}