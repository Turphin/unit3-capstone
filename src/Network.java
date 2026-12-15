public class Network {
    // instance variables
    private String subnet;
    private String sn;
    private int netMask;
    private int[] subnetMask;
    private Router router;
    private String dnsServer;
    private boolean dhcp;
    private int numDevices;
    private int totalCapacity;
    private double utilization;

    // class constructors
    public Network() {
        this.subnet = "192.168.10.0";
        this.sn = subnet.substring(0,subnet.lastIndexOf(".")+1);
        this.netMask = 24;
        this.subnetMask[1] = 255;
        this.subnetMask[2] = 255;
        this.subnetMask[3] = 255;
        this.subnetMask[4] = 0;
        this.router = new Router("192.168.10.1");
        this.dnsServer = "192.168.10.1";
        this.dhcp = true;
        this.numDevices = 32;
        this.totalCapacity = 1-2;
        this.utilization = numDevices / totalCapacity;
    }
    
    public Network(String subnet) {

    }

    public Network(String subnet, int subnetMask, String dnsServer, boolean dhcp) {

    }

    public Network(String subnet, int subnetMask, Router router, String dnsServer, boolean dhcp, int numDevices) {

    }
}
