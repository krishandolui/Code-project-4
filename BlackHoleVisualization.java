// import java.util.Scanner ;

// public class CircularQueue{
//     int size ;
//     int front ,rear ;
//     int [] queue;


//     CircularQueue(int size){
//         this.size = size;
//         queue = new int[size];
//         front = -1 ;
//         rear = - 1 ;
//     }

//     boolean isFull(){
//         return ( front == 0 && rear == size  - 1 ) || ( front == rear + 1 );

//     }

//     boolean isEmpty(){
//         return front == -1 ;
//     }

//     void enqueue( int data ){
//         if ( isFull()){
//             System.out.println("Queue is full !");
//             return  ;
//         }

//         if ( front == -1) front = 0 ;


//         rear = ( rear + 1 ) % size ;
//         queue[rear] = data ;
//         System.out.println(data + " enqueue");
//     }


//     void dequeue(){
//         if ( isEmpty()){
//             System.out.println("Queue is empyt");
//             return ;
//         }


//         System.out.println(queue[front]);

//         if ( front == rear ){
//             front = rear = -1 ;
//         } else {
//             front = ( front + 1 ) % size ;
//         }
//     }


//     void display(){
//         if( isEmpty()){
//             System.out.println("Queue is empty");
//             return ;
//         }

//         System.out.println("Circular queue elements ");
//         int i = front ;
//         while ( true ){
//             System.out.println(queue[i] + " ");
//             if ( i == rear ) break ;
//             i =  ( i + 1 ) % size ;
//         }
//         System.out.println();
//     }


//     public static void main( String [] args ){
//         Scanner sc = new Scanner(System.in);
//         System.out.println("Enter the size of circular queue:");
//         int n = sc.nextInt();


//         CircularQueue cq = new CircularQueue(n);
//         int choice , value ;



//         while ( true ){
//             System.out.println("\n ---- Circular Queue Operartion ---");
//             System.out.println("1. Enqueue");
//             System.out.println("2. Queue");
//             System.out.println("3. Display");
//             System.out.println("4. Exit");
//             System.out.println("Enter your choice");
//             choice = sc.nextInt();


//             switch(choice){
//                 case 1:
//                 System.out.println("ENter the value to enqueue");
//                 value = sc.nextInt();
//                 cq.enqueue(value);
//                 break ;


//                 case 2 :
//                 cq.dequeue();
//                 break ;


//                 case 3:
//                 cq.display();
//                 break ;


//                 case 4:
//                 System.out.println("EXisting...");
//                 System.exit(0);


//                 default:
//                 System.out.println("Invalid choice !");
//             }
//         }
//     }
// }
import javax.swing.*;
import java.awt.*;
import java.awt.geom.Ellipse2D;
import java.awt.image.BufferedImage;

public class BlackHoleVisualization extends JPanel {

    private final int BLACK_HOLE_RADIUS = 100;
    private final int EVENT_HORIZON_RADIUS = 50; // Smaller radius for the actual "hole"
    private BufferedImage backgroundTexture;

    public BlackHoleVisualization() {
        setPreferredSize(new Dimension(800, 600));
        // Create a simple starry background texture
        backgroundTexture = new BufferedImage(800, 600, BufferedImage.TYPE_INT_RGB);
        Graphics2D g2d = backgroundTexture.createGraphics();
        g2d.setColor(Color.BLACK);
        g2d.fillRect(0, 0, 800, 600);
        g2d.setColor(Color.WHITE);
        for (int i = 0; i < 500; i++) {
            int x = (int) (Math.random() * 800);
            int y = (int) (Math.random() * 600);
            g2d.fillOval(x, y, 2, 2);
        }
        g2d.dispose();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;

        // Draw the distorted background
        drawDistortedBackground(g2d);

        // Draw the black hole's accretion disk (simplified)
        int centerX = getWidth() / 2;
        int centerY = getHeight() / 2;

        // Accretion disk
        GradientPaint gp = new GradientPaint(
                centerX - BLACK_HOLE_RADIUS, centerY, new Color(255, 150, 0, 150),
                centerX + BLACK_HOLE_RADIUS, centerY, new Color(255, 0, 0, 50));
        g2d.setPaint(gp);
        g2d.fill(new Ellipse2D.Double(centerX - BLACK_HOLE_RADIUS, centerY - BLACK_HOLE_RADIUS / 2,
                BLACK_HOLE_RADIUS * 2, BLACK_HOLE_RADIUS));

        // Event Horizon (the actual "black" part)
        g2d.setColor(Color.BLACK);
        g2d.fill(new Ellipse2D.Double(centerX - EVENT_HORIZON_RADIUS, centerY - EVENT_HORIZON_RADIUS,
                EVENT_HORIZON_RADIUS * 2, EVENT_HORIZON_RADIUS * 2));

        // Outline for visual clarity
        g2d.setColor(Color.DARK_GRAY);
        g2d.draw(new Ellipse2D.Double(centerX - EVENT_HORIZON_RADIUS, centerY - EVENT_HORIZON_RADIUS,
                EVENT_HORIZON_RADIUS * 2, EVENT_HORIZON_RADIUS * 2));
    }

    private void drawDistortedBackground(Graphics2D g2d) {
        int centerX = getWidth() / 2;
        int centerY = getHeight() / 2;

        for (int y = 0; y < getHeight(); y++) {
            for (int x = 0; x < getWidth(); x++) {
                double dx = x - centerX;
                double dy = y - centerY;
                double distance = Math.sqrt(dx * dx + dy * dy);

                // Simple lensing effect: pull pixels towards the center
                double distortionFactor = 1.0;
                if (distance > EVENT_HORIZON_RADIUS && distance < BLACK_HOLE_RADIUS * 1.5) {
                    distortionFactor = 1.0 - (1.0 / (distance / 20.0)); // Adjust this for desired distortion
                }

                int sourceX = (int) (centerX + dx * distortionFactor);
                int sourceY = (int) (centerY + dy * distortionFactor);

                // Clamp source coordinates to image bounds
                sourceX = Math.max(0, Math.min(backgroundTexture.getWidth() - 1, sourceX));
                sourceY = Math.max(0, Math.min(backgroundTexture.getHeight() - 1, sourceY));

                Color pixelColor = new Color(backgroundTexture.getRGB(sourceX, sourceY));
                g2d.setColor(pixelColor);
                g2d.fillRect(x, y, 1, 1);
            }
        }
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Black Hole Visualization");
        BlackHoleVisualization panel = new BlackHoleVisualization();
        frame.add(panel);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}