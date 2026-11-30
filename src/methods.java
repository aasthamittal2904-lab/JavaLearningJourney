//import java.util.Scanner;
//import java.util.Random;

public class methods {
    static void multiplication(int n) {
        for (int i = 1; i <= 10; i++) {
            System.out.format("%d X %d = %d", n, i, n * i);
            System.out.println();
        }
    }

    static void pattern(int h) {
        for (int i = 1; i <= h; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
    static int sumnatural(int n){
        if(n==1){
            return 1;
        }
        return n+ sumnatural(n-1);
    }

    static int fib(int n){
        if(n==1 || n==2){
            return n-1;
        }
        else{
            return fib(n-1)+fib(n-2);
        }
    }
    static int avg(int...arr){
        int sum=0;
        int avg;
        for(int a:arr){
            sum +=a;
        }
        avg = sum/(arr.length);
        return avg ;
    }

    public static void main(String[] args) {
        /*int n=5;
        int t1=0,t2=1;
        System.out.print(t1+" "+t2+" ");
        for(int i=2;i<n;i++){
            int t3 = t1+t2;
            System.out.print((t3+" "));
             t1= t2;
             t2=t3;

        }*/
       int s = avg(5,4,6,7,8,9,2,1);
        System.out.println(s);
    }
}
