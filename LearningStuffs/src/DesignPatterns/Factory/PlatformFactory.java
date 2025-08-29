package DesignPatterns.Factory;

public class PlatformFactory {

    public static Platform getPlatformFactory(String platformName) {
        Platform platform = null;
        if(platformName.equalsIgnoreCase("Android")) {
            platform = new Android();
        }
        else if(platformName.equalsIgnoreCase("IOS")) {
            platform = new IOS();
        }
        else {
            throw new IllegalArgumentException("Invalid platform provided");
        }
        return platform;
    }

}
