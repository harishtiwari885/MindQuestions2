import java.util.*;
class ArrayIsPalindromeOrNot{
    static String thor(int[] arr){
        boolean check = true;
        for(int d = 0 ; d < arr.length / 2 ; d++){
            if(arr[d] != arr[arr.length - 1 - d]){
                check = false;
                break;
            }
        }
        if(check == true){
            return "The Array is Palindrome!";
        }
        else{
            return "The Array is Not a Palindrome!";
        }
    }
    public static void main(String[] args){
        Scanner j = new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int size = j.nextInt();
        int[] a = new int[size];
        System.out.println("Enter the Array Elements: ");
        for(int c = 0 ; c < a.length ; c++){
            a[c] = j.nextInt();
        }
        // original array 
        System.out.println("The Original Array is: ");
        System.out.println(Arrays.toString(a));
        String result = thor(a);
        System.out.println(result);
    }
}