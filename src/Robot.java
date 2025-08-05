public class Robot implements Operator {
    private int rating;
    private String manufacturer;
    private String message;

    public Robot(int rating, String manufacturer) {
        this.rating = rating;
        this.manufacturer = manufacturer;
    }

    @Override
    public String toString(){
        String robotData = "";
        robotData = robotData + "Rating: " + rating + ", Manufacturer: " + manufacturer + ", message: " + message;
        return robotData;
    }

    @Override
    public void changeRating(int value) {
        if  (value >= 0 && value <= 100) {
            this.setRating(value);
        }

    }

    @Override
    public void sendMessage(String message) {
        this.message = "\n *****ROBOTOPERATOR***** \n " + message.toUpperCase() + "\n *****ROBOTOPERATOR*****";
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
