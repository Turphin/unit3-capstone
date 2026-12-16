import java.util.HexFormat;
public class Router {
    // instance variables
    private String manufacturer;
    private String model;
    private final String macAddress;
    private double portSpeed; // in Mbps
    private String ipAddress;

    // static instance variables
    private static final String macVendorID = "72:E1:5F";

    // object constructors
    public Router() {
        this.manufacturer = "Ubiquiti";
        this.model = "UniFi UDR7";
        this.macAddress = generateMacAddress();
        this.portSpeed = 2500.0;
        this.ipAddress = "192.168.10.1";
    }

    public Router(String ipAddress) {
        this.manufacturer = "Ubiquiti";
        this.model = "UniFi UDR7";
        this.macAddress = generateMacAddress();
        this.portSpeed = 2500.0;
        this.ipAddress = ipAddress;
    }

    public Router(String manufacturer, String model, String macAddress, double portSpeed, String ipAddress) {
        this.manufacturer = manufacturer;
        this.model = model;
        this.macAddress = macAddress;
        this.portSpeed = portSpeed;
        this.ipAddress = ipAddress;
    }

    // static methods
    private static String generateMacAddress() {
        HexFormat hex = HexFormat.of().withUpperCase();
        int deviceIDint = (int)(Math.random()*16777214+1);
        String deviceIDraw = hex.toHexDigits(deviceIDint).substring(2);
        String vendorID = macVendorID;
        String deviceID = "";
        for (int i = 0; i < deviceIDraw.length(); i+=2) {
            deviceID += ":" + deviceIDraw.substring(i, i+2);
        }
        String mac = vendorID +  deviceID;
        return mac;
    }

    // object methods
    public String getManufacturer() {
        return manufacturer;
    }

    public String getModel() {
        return model;
    }

    public String getProduct() {
        return manufacturer + " " + model;
    }

    public double getPortSpeed() {
        return portSpeed;
    }

    public String getMacAddress() {
        return macAddress;
    }

    public String getIpAddress() {
        return ipAddress;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void setPortSpeed(double portSpeed) {
        this.portSpeed = portSpeed;
    }

    public void setMacAddress(String macAddress) {
        System.out.println("[ERROR] MAC addresses are final once set and cannot be edited!");
    }

    public void setIpAddress(String ipAddress) {
        this.ipAddress = ipAddress;
    }

    public String toString() {
        String result = "";
        result += manufacturer + " " + model + "\n";
        result += "IP: " + ipAddress + "\n";
        result += "MAC: " + macAddress;
        return result;
    }

    public static void main(String[] args) {
        generateMacAddress();
    }
}