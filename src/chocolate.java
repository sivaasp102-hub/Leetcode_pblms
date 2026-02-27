import java.util.*;
class chocolate{
    public static void main(String args[]){
        int[] candytypes = {1,1,3,4,5,6,2,3};
        Set<Integer> types = new HashSet<>();
        for(int i : candytypes){
            types.add(i);
        }
        int result = Math.min(types.size(),candytypes.length/2);
        System.out.print("Alice can eat "+ result + " chocolates");
    }
}