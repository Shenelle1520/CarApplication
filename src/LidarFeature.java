// class LidarFeature
// Parent: VFeature
//parent to child relationship means everything the parent has the child also has - inheritance
// Simulates LIght Detection And Ranging for light-based
//    remote object sensing, poorly
public class LidarFeature extends VFeature {

    public LidarFeature(String featureName, String featureDescription) {
        super(featureName, featureDescription);
    }
//super is a reference to parent calling for a feature and description referencing the VFeature

    // TBD: More realistic Lidar simulator
    @Override
    public String doOperation() {
        return "Lidar shows target at 1000m";
    }
//doOperation does the instance it was designed to do
    //in this casse it is a placeholder that must be overidden
}
