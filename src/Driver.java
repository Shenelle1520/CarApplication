public class Driver implements Operator {
    private String firstName;
    private String lastName;
    private int age;
    private int rating;
    private String message = "";

    public Driver(String firstName, String lastName, int age, int rating) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.rating = rating;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    @Override
    public String toString() {
        String driverData = "";
        driverData = driverData + "Name: " + firstName + " " + lastName + ", Age: " + age + ", Rating: " + rating + ", message: " + message;
        // \n moves the string to the next line like a typewriter
        return driverData;
    }

    @Override
    public void changeRating(int value) {
        if  (value >= 0 && value <= 100) {
            this.setRating(value);
        }

    }

    @Override
    public void sendMessage(String message) {
        this.message = message;

    }
}
