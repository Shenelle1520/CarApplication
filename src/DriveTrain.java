public class DriveTrain {
    //member data
    private String engineType;
    private int horsePower;
    private int currentRPM;
    //not member data, simply a constant, because the word static makes it equal for every single object in the class
    //final means it is final and cannot be changed, can only set it one time
    public static final int REDLINE = 6000;

    //default constructor sets the default parameters but doesn't accept parameters

    public DriveTrain() {
        engineType = "350";
        horsePower = 250;
        currentRPM = 0;
        //"" are used for character inputs. Numerical inputs do not require "".
    }
        //Overloaded constructor, which is another method that shares a list of parameters with the same signature.
        public DriveTrain(String engineType, int horsePower, int currentRPM) {
            this.engineType = engineType;
            this.horsePower = horsePower;
            this.currentRPM = currentRPM;
        }

        //ALL getters and setters are listed below
        public String getEngineType() {
            return engineType;
        }

        public void setEngineType(String engineType) {
            this.engineType = engineType;
        }

        public int getHorsePower() {
            return horsePower;
        }

        public void setHorsePower(int horsePower) {
            this.horsePower = horsePower;
        }

        public int getCurrentRPM() {
            return currentRPM;
        }

        public void setCurrentRPM(int currentRPM) {
            this.currentRPM = currentRPM;
        }


    }
