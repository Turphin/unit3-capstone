public class Network {
    // instance variables
    private String subnet;
    private int cidr;
    private Router router;
    private String dnsServer;
    private boolean dhcp;
    private int numDevices;
    private int totalCapacity;
    private double maxSpeed;

    // static variables
    private static int numNetworks = 0;

    // object constructors
    public Network() {
        this.subnet = "192.168.10.0";
        this.cidr = 24;
        this.router = new Router("192.168.10.1");
        this.dnsServer = "192.168.10.1";
        this.dhcp = true;
        this.numDevices = 32;
        this.totalCapacity = calculateDevicesFromCIDR(cidr)-2;
        this.maxSpeed = 1000.0;
        numNetworks ++;
    }

    public Network(String subnet, int cidr, boolean dhcp) {
        this.subnet = subnet;
        this.cidr = cidr;
        this.router = new Router("192.168.10.1");
        this.dnsServer = this.router.getIpAddress();
        this.dhcp = dhcp;
        this.numDevices = 32;
        this.totalCapacity = calculateDevicesFromCIDR(cidr)-2;
        this.maxSpeed = 1000.0;
        numNetworks ++;
    }

    public Network(String subnet, int cidr, Router router, String dnsServer, boolean dhcp, int numDevices, double maxSpeed) {
        this.subnet = subnet;
        this.cidr = cidr;
        this.router = router;
        this.dnsServer = dnsServer;
        this.dhcp = dhcp;
        this.numDevices = numDevices;
        this.totalCapacity = calculateDevicesFromCIDR(cidr)-2;
        this.maxSpeed = maxSpeed;
        numNetworks ++;
    }

    // static methods
    private static int calculateDevicesFromCIDR(int cidr) {
        return (int)(Math.pow(2,(32-cidr)));
    }


    public static int getNumNetworks() {
        return Network.numNetworks;
    }

    // object methods
    public String getSubnet() {
        return this.subnet;
    }

    public int getCidr() {
        return this.cidr;
    }

    public Router getRouter() {
        return this.router;
    }

    public String getDnsServer() {
        return this.dnsServer;
    }

    public boolean isDhcp() {
        return this.dhcp;
    }

    public int getNumDevices() {
        return this.numDevices;
    }

    public int getTotalCapacity() {
        return this.totalCapacity;
    }

    public double getUtilization() {
        return numDevices / totalCapacity;
    }

    public double getMaxSpeed() {
        return this.maxSpeed;
    }

    public void setSubnet(String subnet) {
        this.subnet = subnet;
        System.out.println("[WARN] Router and device IPs must be updated to the new subnet, or traffic will not be routable!");
    }
    
    public void setNumDevices(int numDevices) {
        this.numDevices = numDevices;
    }

    public String toString() {
        String result = "";
        return result;
    }
}