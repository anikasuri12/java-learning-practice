 /* import java.util.*;
public class javabasics1{
    public static void main(String[] args){
        System.out.println("hello");
        Scanner sc=new Scanner(System.in);
        System.out.println("enter your age");
        int age=sc.nextInt();
        if(age>18){
            System.out.println("can vote");
        }
        else if(age==18){
            System.out.println("congrats you have reached the age to vote");
        }
        else{
            System.out.println("cannot vote");
        }*/
import java.util.*;
public class javabasics{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a number");
        int num=sc.nextInt();
        for(int i=2;i<num;i++){
            if(num==2){
                System.out.println("prime number");
                break;
            }
            if(num%i==0){
                System.out.println("not a prime number");
                break;
            }
            else{
                System.out.println("prime number");
                break;
            }
        }
    }
}


        
    