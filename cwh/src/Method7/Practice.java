package Method7;

public class Practice {
    // p1 : mutiplication funtion ie table printing


    // p1 : pattern * /n ** /n ***  /n****
    static void pattern(int n){
        for(int i=0;i<n;i++){
            for(int j = 0;j<=i;j++){
                System.out.print(" * ");
            }
            System.out.println();
        }
    }

    // p3 write recursive function to calculate sum of natural number
    static int RecSumNatural(int n){
        if(n==1) return 1;
        return n+RecSumNatural(n-1);
    }

    public static void main(String[] args) {
        pattern(3);
        //int c = RecSumNatural(10);
        System.out.println("Sum of natural no : "+ RecSumNatural(10));
    }
}
