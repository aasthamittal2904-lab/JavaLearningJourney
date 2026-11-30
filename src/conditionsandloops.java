import java.util.Scanner;
public class conditionsandloops {
    public static void main (String[]args) {
        // Scanner s = new Scanner (System.in);
        /*switch case
        System.out.println("enter number : ");
        int a= s.nextInt();
        switch(a){
            case 18 :
                System.out.println("you are eligible to vote");
                break;
            case 21 :
                System.out.println("you are going to be 21 ");
            default:
                System.out.println("enjoy");
                }

        System.out.println("enter number plz  : ");
        int a= s.nextInt();
        switch(a){
            case 18 -> System.out.println("you are eligible to vote");
            case 21 -> System.out.println("you are going to be 21 ");
            default -> System.out.println("enjoy");
        }

        //if condition
        System.out.println("enter age plz");
        int age = s.nextInt();
        if (age<18){
            System.out.println("you are not adult ");
        }
        else if(age>18) {
            System.out.println("you are adult");
        }
        else {
            System.out.println("you are exactly 18 ");
        }

        System.out.println("enter student name ");
        String str = s.next();
        System.out.println("enter marks of subject 1 :");
        int sub1 = s.nextInt();
        System.out.println("enter marks of subject 2 :");
        int sub2 = s.nextInt();
        System.out.println("enter marks of subject 3 :");
        int sub3 = s.nextInt();
        System.out.println("enter total marks  :");
        int total = s.nextInt();
        int avg = (sub1+sub2+sub3)/3;
        if(avg>4 && sub1>33 && sub2>33 && sub3>33){
            System.out.println("congrats you are pass ");
        }
        else{
            System.out.println("sorry you are fail ");
        }
        System.out.println("enter weekday plz  : ");
        int weekdays = s.nextInt();
        switch(weekdays) {
            case 1 -> System.out.println("monday");
            case 2 -> System.out.println("tuesday ");
            case 3 -> System.out.println("wednesday");
            case 4 -> System.out.println("thursday ");
            case 5 -> System.out.println("friday ");
            case 6 -> System.out.println("saturday");
            case 7 -> System.out.println("sunday");
            default -> System.out.println("out of range ");
        }

        System.out.println("enter the url");
        String url = s.next();
        if(url.endsWith(".com")){
            System.out.println("it is a commercial website ");
        }
        else if (url.endsWith(".org")) {
            System.out.println("it is a organization  website ");
        }
        else if (url.endsWith(".in")) {
            System.out.println("it is a indian  website ");
        }
        else{
            System.out.println("other website ");
        }
        //to print a pattern
        int n = 4;
        for (int i=n;i>0; i--){
            for (int j=0;j<i;j++){
                System.out.print("*");
            }
            System.out.println( );
        }

        // sum of first n even numbers while loop
        int n = 5;
        int i=0;
        int sum = 0;
        while(i<n){
            sum += 2*i;
            i++;

        }
        System.out.println("sem of even numers are ");
        System.out.println(sum);

        //print multiplication table of number n
        int n = 5 ;
        for(int i = 1;i<=10;i++){
            System.out.printf("%d * %d = %d ",n,i,n*i);
            System.out.println( );
        }
        //print multiplication table of number n in reverse
        int n = 5 ;
        for(int i = 10;i>=1;i--){
            System.out.printf("%d * %d = %d ",n,i,n*i);
            System.out.println( );
        }

        //factorial of a no by for loop
        int n=5;
        int fact = 1 ;
        for(int i=1;i<=n;i++){
            fact *= i;
        }
        System.out.println(fact);

        //factorial using while loop
        int n = 5;
        int i = 1;
        int fact = 1;
        while(i<=n){
            fact *= i;
            i++;
        }
        System.out.println(fact);

        //patern using while loop
        int n = 4;
        int i = n;
        while(i>0){
            int j = 0;
            while(j<i){
                System.out.print("*");
                j++;
            }
            System.out.println( );
            i--;
        }

        //print multiplication table of number n in reverse
        int n = 5;
        int sum = 0;
        for (int i = 10; i >= 1; i--) {
            sum+= n*i;
            System.out.printf("%d * %d = %d ", n, i, n * i);
            System.out.println();
        }
        System.out.println(sum);*/

//sum of even numbers using for loop
        int n = 5;
        int sum = 0;
        for(int i=0;i<n;i++){
            sum+=2*i;
        }
        System.out.println(sum);
    }
}

