public class Break_Continue {
    public static void main(String[] args) {
        // continue; => move to next iteration leaving the remaining code below it
        for (int i=2;i<=10;i+=2){
            if(i==4) continue;
            System.out.print(i+" ");
        }

        System.out.println();
        // break; => break the loop or exit from the loop
        for (int i=2;i<=10;i+=2){
            if(i==6) break;
            System.out.print(i+" ");
        }
    }
}
