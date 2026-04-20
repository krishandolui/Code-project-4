import java.util.Scanner;

public class lchfLecture16 {
    public static void main(String[] args ){
        int age ;
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter ahe ");
        int age = sc.nextInt();

       
        if ( age > 18 ){
            System.out.println("Yes boy u can drive");
        } else {
            System.out.println("No boy u cant drive ");
        }
    }
}
