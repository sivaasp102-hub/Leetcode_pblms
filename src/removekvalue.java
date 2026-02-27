import java.util.*;
class removekvalue{
    public static String calculation(String num, int k){
        int removed = 0;
        Stack <Character> s = new Stack<>();
        for(int i =0;i<num.length();i++){
            char c = num.charAt(i);
            if(s.isEmpty()){
                s.push(c);
            }
            else{
                while(removed < k && !s.isEmpty() && s.peek() > c){
                    removed++;
                    s.pop();
                }
                s.push(c);
            }

        }
        while(!s.isEmpty() && removed<k){
            removed++;
            s.pop();
        }
        String result = "";
        while(!s.isEmpty()){
            result = s.pop() + result;
        }
        int zeroindex =0;
        for(int i =0;i<num.length();i++){
            if(result.charAt(i) != '0'){
                break;
            }
            zeroindex++;
        }
        result = result.substring(zeroindex);
        return result.length() == 0 ? "0" :result;
    }
    public static void main(String[] args){
        String num = "1432219";
        int k =3;
        String res = calculation(num,k);
        System.out.print(res);
    }
}