import java.util.ArrayList;

public class Vehicle {
    //all members are listed below (first)
    private String name;
    private double maxSpeed;
    private int year;
    private int currentSpeed;
    private DriveTrain driveTrain;
    private ArrayList<VFeature> features = new ArrayList<>();
    private Operator operator;
    //the above line connects the current Vehicle to the DriveTrain establishes the relationship (COMPOSITION)

    //constructor
    public double showDistance(double seconds){
        double distance = 0;
        double hours = seconds / 3600;
        distance = this.maxSpeed * hours;
        return distance;
    }
    //set parameters with their constructors is the point at which a vehicle comes into existence
    public Vehicle(String name, double maxSpeed, int year, DriveTrain driveTrain) {
        this.name= name;
        this.maxSpeed = maxSpeed;
        this.year = year;
        this .currentSpeed = 0;
        this.driveTrain = driveTrain;
    }
    public void display() {
        System.out.println("Vehicle name: " + this.name);
        System.out.println("Vehicle year: " + this.year);
        System.out.println("Vehicle max speed: " + this.maxSpeed);
        System.out.println("Vehicle current speed: " + this.currentSpeed);
        System.out.println("Vehicle drive train type: " + this.driveTrain.getEngineType());
        System.out.println("Vehicle drive train horsepower:" + this.driveTrain.getHorsePower());
        System.out.println("Vehicle drive train current RPM: " + this.driveTrain.getCurrentRPM());
        System.out.println(this.operator.toString());
    }
    public int getCurrentSpeed() {
        return currentSpeed;
    }
    public void setCurrentSpeed(int currentSpeed) {
        //this refers to the currentSpeed (input) used here vs the class variable
       // if ((currentSpeed > 0) && (currentSpeed < 20000))
           this.currentSpeed = currentSpeed;
    }

    public void setMaxSpeed(double greatestSpeed){
        //double means decimal point to the hundreths
        maxSpeed = greatestSpeed;
    }
//Getters and Setters always go at the bottom
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getMaxSpeed() {
        return maxSpeed;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public DriveTrain getDriveTrain() {
        return driveTrain;
    }

    public void setDriveTrain(DriveTrain driveTrain) {
        this.driveTrain = driveTrain;
    }

    public Operator getOperator() {
        return operator;
    }

    public void setOperator(Operator operator) {
        this.operator = operator;
    }

    public void addFeature(VFeature feature) {
        this.features.add(feature);
    }

    public void updateOperatorRating(int value) {
        this.operator.changeRating(value);
    }

    public void sendOperatorMessage(String message){
        this.operator.sendMessage(message);
    }
}

