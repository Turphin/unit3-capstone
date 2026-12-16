import java.util.HexFormat;
public class Router {
    // instance variables
    private String manufacturer;
    private String model;
    private String macAddress;
    private String portSpeed;
    private String ipAddress;

    // static instance variables
    private long macVendorID = 0;

    // object constructors
    public Router() {
        this.manufacturer = "";
        this.model = "";
        this.macAddress = "";
        this.portSpeed = "";
        this.ipAddress = "";
    }

    public Router(String ipAddress) {
        this.manufacturer = "";
        this.model = "";
        this.macAddress = "";
        this.portSpeed = "";
        this.ipAddress = ipAddress;
    }

    // object methods
    public String getIpAddress() {
        return ipAddress;
    }

    public String toString() {
        String result = "";
        return result;
    }
}