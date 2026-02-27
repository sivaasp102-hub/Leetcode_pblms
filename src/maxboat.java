import java.util.Arrays;

class maxboat{
    public static void main(String[] args){
        int[] people = {4,3,1,2};
        int n = people.length;
        int left = 0;
        int right = n -1;
        int limit = 4;
        int boatused =0;
        Arrays.sort(people);
        while(left <= right){
            boatused += 1;
            if(people[left] + people[right] < limit){
                left++;
            }
            right--;
        }
        System.out.print(boatused);
    }
}