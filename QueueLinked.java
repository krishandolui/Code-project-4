import java.util.Scanner ;

class Node {
    int data ;
    Node next ;


    Node( int data ){
        this.data = data ;
        this.data = null ;
    }
}

class Queue{
    Node front , rear ;

    Queue (){
        front = rear = null ;
    }

    void enqueue( int data ){
        Node newNode = mew Node(data);

        if ( rear == null ){
            front = rear = newNode ;
            System.out.println( data + " enqueue");
            return ;
        }

        rear.next = newNode ;
        rear = newNode ;
        System.out.println(data + "enqueue");

    }

    void dequeue(){
        if ( front == null ){
            System.out.println("Queue is empty");
            return ;
        }

        System.out.println(front.data + "dequeed.");
        front = front.next ;


        if ( front == null )
        rear = null ;
    }

    void display(){
        if ( front == null ){
            System.out.println("Queue is empty!");
            return ;
        }

        Node temp = front ;
        System.out.println("Queue is elements ");
        while ( temp != null ){
            System.out.println(temp.data + " ");
            temp = temp.next ;
        }
        System.out.println();
    }
}

public class QueueLinked(){
    public static void main( String[] args ){
       Queue q = new Queue();
       Scanner sc = new Scanner(System.in);
       int choice , value ;


       while(true){
        System.out.println("\n--- Queue linked list ----");
        System.out.println("1. Enqueue");
        System.out.println("Dequeue");
        System.out.println("Display");
        System.out.println("4.Exit");
        System.out.println("Enter your choice");
        choice = sc.nextInt();


        switch(choice){
            case 1:
            System.out.println("Enter the value to enqueue");
            value = sc.nextInt();
            q.enqueue(value);
            break ;



            case 2:
            q.dequeue();
            break ;



            case 3 :
            q.display();
            break;

            case 4 :
            System.out.println("Exixting program");
            System.exit(0);


            default:
            System.out.println("Invalid choice |");
        }
       }
    }
    }