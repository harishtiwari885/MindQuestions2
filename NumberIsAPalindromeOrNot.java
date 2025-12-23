import java.util.*;
class NumberIsAPalindromeOrNot{
    static String thor(int a){
        int temp = a;
        int rev = 0;
        while(a > 0){
            int b = a % 10;
            rev = rev * 10 + b;
            a = a / 10;
        }
        if(temp == rev){
            return "This is a Palindrome Number!";
        }
        else{
            return "This is not a Palindrome Number!";
        }
    }
    public static void main(String[] args){
        Scanner j = new Scanner(System.in);
        System.out.print("Enter the Number: ");
        int num = j.nextInt();
        String result = thor(num);
        System.out.println(result + ": " + num);
    }
}