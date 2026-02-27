import java.util.*;
class BC_in_A{
    public static boolean check(String a , String b, String c){
        StringBuilder sb = new StringBuilder();
        sb.append(c).append(b);
        for(int i =0;i<sb.length();i++) {
            if (a.indexOf(sb.charAt(i)) == -1){
                return false;
            }
        }
        return true;
    }
    public static void main(String args[]){
        String a = "abcdeftghujikl";
        String b = "ab";
        String c = "ab";
        if(check(a,b,c)){
            System.out.print("Yes");
        }
        else{
            System.out.print("no");
        }
    }
}