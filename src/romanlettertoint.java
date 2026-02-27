import java.util.*;
class romanlettertoint{
    public static int integer(String s ){
        Map<Character,Integer> map = new HashMap<>();
        map.put('I',1);
        map.put('V',5);
        map.put('X',10);
        map.put('L',50);
        map.put('C',100);
        map.put('D',500);
        map.put('M',1000);

        int n =0;
        for(int i =0;i<s.length();i++){
            char c = s.charAt(i);
            if(i < s.length()-1 && map.get(s.charAt(i+1)) > map.get(c)){
                n += map.get(s.charAt(i+1) - map.get(c));
                i+=1;
            }
            else{
                n+=map.get(c);
            }
        }
        return n;
    }
    public static void main(String args[]){
        String s = "XXVII";
        System.out.print(integer(s));
    }
}