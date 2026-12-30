import java.util.*;  //for taking input from user ye likhna pdta h
public class javarevise{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);       //how to take inputs
        System.out.println("enter a");            //print ke lie system.out. print ya println for next line
        int a=sc.nextInt();
        System.out.println("enter b");
        int b=sc.nextInt();
        System.out.println("sum is "+(a+b));

        if (a>b){
            System.out.println("a is greater");    //if else wgera
        }
        else if (b>a){
            System.out.println("b is greater");
        }
        else{
            System.out.println("both are equal");
        }
        int number=(5>3)?5:3;   //ternary operator-agr true h to 5 print wrna 3
        System.out.println(number);

        //switch statement,while loop,do while loop,for loop,break and continue statement
        //patterns eg ek kr rhi
        for (int i=0;i<4;i++){      //patterns eg
            for (int j=0;j<=i;j++){
                System.out.print("* ");
            }
            System.out.println();
        }

        //do javarevise2 after this usme functions and all hai



    }
}