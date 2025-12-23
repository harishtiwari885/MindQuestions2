import java.util.*;
class PrintEachCharacterOfAString{
    public static void main(String[] args){
        Scanner j = new Scanner(System.in);
        System.out.print("Enter the name: ");
        String name = j.nextLine();
        // printing each charcter of a string
        for(int b = 0 ; b < name.length() ; b++){
            char ch = name.charAt(b);
            System.out.println("Character At String Index: " + b + " is: " + ch);
        }
    }
}