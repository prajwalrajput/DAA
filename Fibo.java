import java.util.Scanner;

public class Fibo{
    static int Rec(int n){
        if(n<=1){
            return n;
        }
        return Rec(n-1)+Rec(n-2);
    }
    
    static void NonRec(int n){
        int a=0,b=1,c;
        System.out.print(a+" "+b+" ");
        for(int i=2;i<n;i++){
            c=a+b;
            System.out.print(c+" ");
            a=b;
            b=c;
        }
        System.out.println();
    }



    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter no : ");
        int n= sc.nextInt();
        System.out.println("Non Reccursive :");
        NonRec(n);
        System.out.println("Non Reccursive :");
        for(int i=0;i<n;i++){
            System.out.print(Rec(i)+" ");
        }
        System.out.println();
    }
}