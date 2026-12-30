public class sortinglearn{
    public static void bubblesort(int arr[]){
        for(int i=0;i<arr.length;i++){
            int a=arr[i];
            int b=arr[i+1];
            if (a>b){
                int c=a;
                b=c;
                a=b;
            }
        }
    }
    public static void main(String args[]){
        int arr[]={2,5,4,1,3};
        bubblesort(arr);
    }
}
