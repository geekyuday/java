public class javaloops {
    public static void main(String[] args) {
        System.out.println("Even number less than 10");

        // For Loop
        for (int i=2;i<=10;i+=2)
            System.out.print(i+" ");
        System.out.println();
        System.out.println("Odd number less than 15");

        // While Loop
        int i = 1;
        while(i<=15){
            System.out.print(i+" ");
            i+=2;
        }

        // Do while loop
        i = 0;
        do{
            System.out.println("hello Duniya");
            i++;
        }
        while(i<5);
    }
}
