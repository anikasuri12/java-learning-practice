public class javarevise2 {

    public static int sum(int a,int b){   //function kaise bnate h
        System.out.println(a+b);
        return 0;
    }

    public static int printarr(int numbers[]){
        for (int i=0;i<numbers.length;i++){
            System.out.println(numbers[i]);
        }
        return 0;
    }

    //func overloading,call by val,call by ref,binary search,linear search,reversing arr,swapping,subarrays,
    //subarrays,max sum of subarr-3 methods,trapping rainwater,,sorting,2d arr,spiral matrix,diagonal sum.--DO ALL THESE
    

    public static void main(String args[]){
        int a=10;
        int b=5;
        sum(a,b);   //function call
        int numbers[]={5,4,3,2,1};
        printarr(numbers);
    }


    
    
}
