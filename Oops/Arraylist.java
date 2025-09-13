package Oops;

import java.util.*; // Import all feature of function

public class Arraylist {

    // Creating own arrayList
    public static class arraylist{
        int[] arr = new int[2];
        int index = 0;
        int size = 0;

        public void add(int ele){
            if(size == arr.length){
                int[] brr = Arrays.copyOf(arr,arr.length*2);
                arr = brr;
            }
            arr[index] = ele;
            index++;
            size++;
        }
    }

    public static void main(String[] args) {
        ArrayList<Integer> arr = new ArrayList<>(2);

        arr.add(1);
        arr.add(2);
        arr.add(3);
        arr.set(2,20);
        arr.add(4);
        System.out.println(arr.size());
        System.out.println(arr);



        arraylist arr1 = new arraylist();
        arr1.add(10);
        arr1.add(20);
        arr1.add(30);
        System.out.println(arr1.size);

    }
}
