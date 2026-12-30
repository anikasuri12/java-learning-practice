import java.util.*;
public class javaprac1 {
    public static void printhw(String args[]){
        System.out.println("hello world");
    }

    public static void sum(int a,int b){
        int sum=a+b;
        System.out.println("the sum is "+sum);
        a=5;
        b=10;
    }


    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter first number");
        int a=sc.nextInt();
        System.out.println("enter second number");
        int b=sc.nextInt();

        printhw(args);
        sum(a, b);
    }
}
