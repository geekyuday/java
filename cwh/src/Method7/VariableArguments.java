package Method7;

public class VariableArguments {
    static int sum(int ...arr){
        int result = 0;
        for(int x : arr){
            result += x;
        }
        return  result;
    }
    public static void main(String[] args) {
        System.out.println("Sum is : " + sum(1,5));
        System.out.println("Sum is : " + sum(1,8,9,2,8,78));
        System.out.println("Sum is : " + sum(1,5,7,8,9,9,9,9,5));
    }
}
