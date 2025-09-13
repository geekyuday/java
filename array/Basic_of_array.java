package array;

public class Basic_of_array {
    public static void main(String[] args) {
        int arr1[]; // decleration
        arr1 = new int[10]; //  memory allocation

        int arr[] = new int[5];
        for (int i = 0; i < 5; i++) {
            arr[i] = i;
        }
        // Printing
        for (int i = 0; i < 5; i++) {
            System.out.print(arr[i]+" ");
        }
        System.out.println();

        String names[] ={"Ram","Shyam","Mohan","Krishna"};
        // for each loop
        for(String name : names){
            System.out.println(name);
        }
        System.out.println("size of arr : "+names.length);
    }
}
