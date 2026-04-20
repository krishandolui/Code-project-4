import java.util.Scanner ;

public class sum&product {
    static int findSum ( int arr[]){
        int sum = 0 ;
        for ( int i = 0 ; i < arr.length ; i++){
            sum = sum + arr[i];
        }
        return sum ;
    }

    static int findProduct ( int arr[]){
        int product = 1 ;
        for ( int i = 0 ; i < arr.length ; i++ ){
            product = product * arr[i];
        }
        return product ;
    }

    public static void main( String [] args ){
        Scanner sc = new Scanner(System.in);


        System.out.println("Enter size of array:");
        int n = sc.nextInt();


        int arr[] = new int[n];

        System.out.println("Enter" + n + " Elements: ");
        for ( int i = 0 ; i < n ; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("SUm = " + findSum(arr));
        System.out.println("Product = " + findProduct(arr));
    }
}
