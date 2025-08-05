public class ChickenRunner {
    public static void main(String[] args) {

    System.out.println("Welcome to Car Drive!");

    Vehicle v1 = new Vehicle("Mystery Machine",  8, 89, new DriveTrain("Cummins", 350, 0));

    v1.addFeature(new LidarFeature("LidarMod", "Range finder"));
//this line is creating something new using a constructor of lidar feature
//constructors return where the object lives (address)

    v1.setOperator(new Driver("Jane", "Doe", 25, 10));

    v1.updateOperatorRating(50);

    v1.sendOperatorMessage("Stop the vehicle");

    v1.display();

    v1.setOperator(new Robot(25, "Shadyside Robotics"));

    v1.updateOperatorRating(103);

    v1.sendOperatorMessage("Stop the vehicle");

    v1.display();

    /*Scanner sc = new Scanner(System.in);
    System.out.println("Enter Vehicle Name: ");
    String vehicleName = sc.nextLine();

    System.out.println("Enter Max Speed: ");
    double maxSpeed = sc.nextInt();

    System.out.println("Enter Year: ");
    int year = sc.nextInt();

    System.out.println("Enter Number of Seconds: ");
    double seconds = sc.nextInt();

    Vehicle v2 = new Vehicle(vehicleName, maxSpeed, year);
    v2.display();
    System.out.println(v2.showDistance(seconds));
*/
    }
}
