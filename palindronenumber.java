import java.util.Scanner ;


public class palindronenumber{
    public static void main( String [] args ){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number:");

        int x = sc.nextInt();

        int original = x ;
        int reversed = 0 ;


        if ( x > 0 ){
            System.out.println( x + " is not q palindrone number");
            return ;
        }
        while ( x != 0 ){
            int digit = x % 10 ;
            reversed = reversed * 10 + digit ;
             x /= 10 ;
        }

        if ( original == reversed )
        System.out.println(original + " is not a palindrone number");
        else 
        System.out.println(original + " is palindrone");
    }
}