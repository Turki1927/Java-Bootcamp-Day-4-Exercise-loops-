import java.util.Scanner;

////TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
public class Main {
    public static void main(String[] args) {
//--------------q1-------------
        for (int i = 1; i <= 100; i++) {
            if (i%3==0 && i%5==0){
                System.out.println("FizzBuzz");
            }else if (i%5==0){
                System.out.println("Buzz");
            }else if(i%3==0){
                System.out.println("Fizz");

            }else{
                System.out.println(i);
            }
        }

        //------q2-------
        Scanner input = new Scanner (System.in);
        System.out.println("enter String to reverse ");
     String str = input.nextLine();
     //int len = str.length();
        for (int i =str.length()-1;i>=0;i--){
            System.out.print(str.charAt(i));

        }
        System.out.println();
        //---------------q3-----------

        System.out.println("enter number to find factorial");
        int number = input.nextInt();
int result=1;
        for (int i = 2; i <= number; i++){
            result *=i;
        }
        System.out.println(result);

//--------q4----------

        System.out.println("enter the number and power");
       int base = input.nextInt();
       int power=input.nextInt();
       int res=1;
      while (power!=0){
          res*=base;
          --power;

      }
        System.out.println("the result ="+res);


//-------q5--------


        System.out.println("enter numbers to find the sum of even and odd numbers (enter 0 to exite)");
        int sumeven = 0;
        int sumodd = 0;
        while (true) {
            int num = input.nextInt();
            if (num == 0) { // to stop the program
                break;
            }
            if (num % 2 == 0) {
                sumeven =sumeven+ num;
            } else {
                sumodd =sumodd+ num;
            }
        }

        System.out.println("sum of even numbers " + sumeven);
        System.out.println("sum of odd numbers " + sumodd);


//-------q6----------
        System.out.println("enter number to check if its prime number or not");
        int prime = input.nextInt();
        if(prime<=1){
            System.out.println("not prime number");
        }else {
            boolean flag=true;
            for (int i = 2; i < prime; i++) {
                if (prime % i == 0) {
                    flag = false;
                    break;
                }
            }
                if(flag){
                    System.out.println("prime number");
                }else{
                    System.out.println("not prime number");

            }

        }

        //--------q7--------

        for(int i = 1; i <= 4; i++){
            System.out.println("week"+i);
            for(int j = 1; j <= 7; j++){
                System.out.println("day"+j);

            }
        }

        //--------q8-------

        System.out.println("enter word to check if its palindrome or not");
String str1 = input.next();
str1=str1.toLowerCase();
String reverse="";
for(int i =str1.length()-1 ;i>=0 ;i--){
    reverse=reverse + str1.charAt(i);
}
if(str1.equals(reverse)){
    System.out.println("it is a palindrome");
}else{
    System.out.println("it is not a palindrome");
}





    }
}