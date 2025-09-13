public class Array {
    public static void main(String[] args) {
        /* Classroom of 50 students - you have to store it
        you have two options
        1. 50 variable
        2. Using array
        */

//        int marks[];
//        marks= new int[5];
//        marks[0] = 1;
//        marks[1] = 10;
//        marks[2] = 100;
//        marks[3] = 101;
//        marks[4] = 111;
//
//        for(int x:marks){
//            System.out.print(x+", ");
//        }
//        System.out.println("\nLength of Array : "+marks.length);



        int []arr;
        arr = new int[5];
        for(int i=0; i<5;i++){
            arr[i]= i;
        }
        for(int x: arr){
            System.out.println(x);
        }
        System.out.println("Size : " +arr.length);
    }
}
