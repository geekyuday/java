public class Sorting {

    static void Bubble_Shot(int arr[],int n){
        for(int i=0;i<n-1;i++){
            for(int j=0;j<n-1-i;j++){
                if(arr[j]>arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1]=temp;

                }
            }
        }
    }


    static void Selection(int arr[],int n){
        for(int i=0;i<n;i++){
            int mi = 0;
            int minidx = 0;
            for(int j=i;j<n;j++){
                if(arr[j]<mi){
                    mi = arr[j];
                    minidx = j;
                }
            }
            int temp = arr[i];
            arr[i] = arr[minidx];
            arr[minidx]=temp;
        }
    }


    static void Insertion(int arr[],int n){
        for(int i=0;i<n;i++){
            int j = i;
            while(j>=1 && arr[j]<arr[j-1]){
                int temp = arr[j];
                arr[j] = arr[j-1];
                arr[j-1]=temp;
                j--;
            }
        }
    }

    public static void main(String[] args) {
        int arr[] = {5,1,3,0,4,9,6};
        int n = arr.length;

        System.out.print("Bubble shorted list is : ");
        Bubble_Shot(arr,n);
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }

        System.out.println();
        int arr2[] = {4,8,3,82,7,92,4,5,79};
        n = arr2.length;
        System.out.print("Selection shorted list is : ");
        Selection(arr2,n);
        for(int i=0;i<arr2.length;i++){
            System.out.print(arr2[i]+" ");
        }

        System.out.println();
        int arr3[] = {23,8,2,963,1,81,45,6,28};
        n = arr.length;
        System.out.print("Insertion shorted list is : ");
        Insertion(arr3,n);
        for(int i=0;i<arr3.length;i++){
            System.out.print(arr3[i]+" ");
        }
    }
}