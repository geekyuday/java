public class Stack_implementation
{
    
    int top = -1;
    int arr[] = new int[10];
    public static void push(int top,int arr[],int data){
        if(top == arr.length) {
            System.out.println("stack is overflow");
        }
        else{
            arr[top++]  = data;
        }
    }

    public static void pop(int top){
        if(top == -1){
            System.out.println("Stack is underflow");
        }
        else{
            top--;
        }
    }
    public static void main(String[] args) {

    }
}
