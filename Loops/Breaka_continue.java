package Loops;

public class Breaka_continue {
    public static void main(String[] args) {
        System.out.print("Break = break the loop exit from loop");
        System.out.println();
        for (int i = 0; i < 10; i++) {
            System.out.print(i+" ");
            if(i==3) break;
        }
        System.out.println();
        System.out.println("Now continue = Skip the current iteration");
        for (int i = 0; i < 10; i++) {
            System.out.print(i+" ");
            if(i==5) continue;
        }
    }
}
