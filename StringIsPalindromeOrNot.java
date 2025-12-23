import java.util.*;
class StringIsPalindromeOrNot{
    static String thor(String a){
        boolean check = true;
        for(int b = 0 ; b < a.length() / 2 ; b++){
            char ch = a.charAt(b);
            char dh = a.charAt(a.length() - 1 - b);
            if(ch != dh){
                check = false;
                break;
            }
        }
        if(check == true){
            return "The String is Palindrome!";
        }
        else{
            return "The String is not a Palindrome!";
        }
    }
    public static void main(String[] args){
        Scanner j = new Scanner(System.in);
        System.out.print("Enter the String: ");
        String s = j.nextLine();
        String result = thor(s);
        System.out.println(result + ": " + s);
        
    }
}