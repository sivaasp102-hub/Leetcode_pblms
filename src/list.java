import java.util.*;

class dynamicarray{
    final private int initialcapacity = 2;
    private int size;
    private int capacity;
    int arr[];

    dynamicarray(){
        arr = new int[initialcapacity];
        size =0;
        capacity = initialcapacity;
    }
    private void expand(){
        if(size >= capacity){
            capacity *=2;
            arr = Arrays.copyOf(arr,capacity);
        }
    }
    public void append(int value){
        if(size >= capacity){
            expand();
        }
        arr[size++] = value;
    }

    public void display(){
        for(int i =0;i<size;i++){
            System.out.print(arr[i] + " ");
        }
    }

    public void delete(int pos){
        for(int i =pos+1;i<arr.length;i++){
            arr[i-1] = arr[i];
        }
        size--;
    }

    public void insertAtPos(int value , int pos){
        if(size >= capacity){
            expand();
        }
        for(int i = size-1;i>=pos;i--){
            arr[i+1] = arr[i];

        }
        arr[pos] = value;
        size++;

    }
    public void sort(){
        for(int i =0;i<size-1;i++){
            for(int j = i+1;j<size;j++){
                if(arr[i] > arr[j]){
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }
        for(int i =0;i<size;i++){
            System.out.print(arr[i] + " ");
        }
    }
    public int search(int value){
        for(int i =0;i<size;i++){
            if(value == arr[i]){
                return i;
            }
        }
        return -1;
    }
    public void getindex(int value){
        for(int i =0;i<size;i++){
            if(arr[i] == value){
                System.out.print(i);
                break;
            }
        }
    }

    public void clear(){
        for(int i =0;i<size;i++){
            arr[i] = 0;
        }
    }



}
public class list{
    static int value;
    public static void main(String args[]) {
        Scanner s = new Scanner(System.in);
        int choice;
        dynamicarray d = new dynamicarray();
        while (true) {
            System.out.print(" \n Enter your choice: ");
            choice = s.nextInt();
            switch(choice){
                case 1:
                    System.out.print("Enter the value to add: ");
                    value = s.nextInt();
                    d.append(value);
                    break;
                case 2:
                    d.display();
                    break;
                case 3:
                    System.out.print("Enter the value to add: ");
                    value = s.nextInt();
                    int index;
                    System.out.print("Enter the position to add: ");
                    index = s.nextInt();
                   d.insertAtPos( value,  index);
                    break;
                case 4:
                    int pos;
                    System.out.print("Enter the position to delete: ");
                    pos = s.nextInt();
                    d.delete(pos);
                    break;
                case 5:
                    System.exit(0);
                    break;
                case 6:
                    d.sort();
                    break;
                case 7:
                    System.out.print("enter the va;ue: ");
                    value = s.nextInt();
                    int c = d.search(value);
                    System.out.print(c);
                    break;
                case 8:
                    System.out.print("enter the va;ue: ");
                    value = s.nextInt();
                    d.getindex(value);
                    break;
                case 9:
                    d.clear();
                    break;
                default:
                    System.out.print("Invalid index!!!");
            }

        }
    }

}