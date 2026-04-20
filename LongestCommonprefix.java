// class Solution {
//     public String longestCommonPrefix( String [] strs ){
//         if ( strs == null || strs.length == 0 ){
//             return "";
//         }

//         String firstString = strs[0];

//         for ( int i = 0 ; i < firstString.length() ; i++ ){
//             char charToCheck = firstString.charAt(i);

//             for ( int j = 0 ; j < strs.length ; j++ ){
//                 String currentString = strs[j];

//                 if ( i == currentString.length() || currentString.charAt(i) != charToCheck ){|
//                 return firstString.substring( 0 , i );

//                 }
//             }
//         }
//         return firstString;
//     }
// }

import java.util.Scanner ; 

class Solution {
    public boolean isPalindrome(int x) {
        if ( x < 0 ){
            return false ;
        }
       int original_n , reversed_n = 0 , remainder ;
       Scanner scanner = new Scanner(System.in);
       System.out.println("Enter the number :");
       int x = scanner.nextLine();


    }
}