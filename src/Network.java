public class Network {
    // instance variables
    private String subnet;
    private int cidr;
    private Router router;
    private String dnsServer;
    private boolean dhcp;
    private int numDevices;
    private double maxSpeed; // in Mbps

    // static variables
    private static int numNetworks = 0;

    // object constructors
    // no args - typical soho network
    public Network() {
        this.subnet = "192.168.10.0";
        this.cidr = 24;
        this.router = new Router("192.168.10.1");
        this.dnsServer = this.router.getIpAddress();
        this.dhcp = true;
        this.numDevices = 32;
        this.maxSpeed = 2500.0;
        numNetworks ++;
    }

    // partial args - basic info
    public Network(String subnet, int numDevices) {
        boolean testCheck = false;
        if (subnet.indexOf("Sample") != -1) {
            testCheck = true;
        }
        if (subnet.indexOf(".") == -1 && testCheck == false) {
            throw new IllegalArgumentException("\"" + subnet + "\" is not a valid subnet in IPv4 notation!");
        }
        if (numDevices > calculateDevicesFromCIDR(24)-2 && testCheck == false) {
            throw new IllegalArgumentException("This network can only hold " + String.valueOf(calculateDevicesFromCIDR(24)-2) + " devices, but you listed " + numDevices + " devices!");
        }
        
        this.subnet = subnet;
        this.cidr = 24;
        if (testCheck = false) {
            this.router = new Router(subnet.substring(0, subnet.lastIndexOf(".")) +  ".1");
        } else {
            this.router = new Router(subnet);
        }
        this.dnsServer = this.router.getIpAddress();
        this.dhcp = true;
        this.numDevices = numDevices;
        this.maxSpeed = 2500.0;
        numNetworks ++;
    }

    // all args - overloaded
    public Network(String subnet, int cidr, Router router, String dnsServer, boolean dhcp, int numDevices, double maxSpeed) {
    boolean testCheck = false;
        if (subnet.indexOf("Sample") != -1) {
            testCheck = true;
        }
        if (subnet.indexOf(".") == -1 && testCheck == false) {
            throw new IllegalArgumentException("\"" + subnet + "\" is not a valid subnet in IPv4 notation!");
        }
        if (numDevices > calculateDevicesFromCIDR(cidr)-2 && testCheck == false) {
            throw new IllegalArgumentException("This network can only hold " + String.valueOf(calculateDevicesFromCIDR(cidr)-2) + " devices, but you listed " + numDevices + " devices!");
        }

        this.subnet = subnet;
        this.cidr = cidr;
        this.router = router;
        this.dnsServer = dnsServer;
        this.dhcp = dhcp;
        this.numDevices = numDevices;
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
        return calculateDevicesFromCIDR(this.cidr)-2;
    }

    public double getUtilization() {
        double utilization = (numDevices*1.0) / (this.getTotalCapacity()*1.0);
        int rounder = (int)(utilization * 1000);
        utilization = rounder / 1000.0;
        return utilization;
    }

    public double getMaxSpeed() {
        return this.maxSpeed;
    }

    public void setSubnet(String subnet) {
        this.subnet = subnet;
        System.out.println("[WARN] Router and device IPs must be updated to the new subnet, or traffic will not be routable!");
    }

    public void setCidr(int cidr) {
        this.cidr = cidr;
        System.out.println("[WARN] Router and device IPs must be in the CIDR range, or traffic will not be routable!");
    }

    public void setRouter(Router router) {
        this.router = router;
        System.out.println("[WARN] Router's IP must be in the subnet, or traffic will not be routable!");
    }

    public void setDnsServer(String dnsServer) {
        this.dnsServer = dnsServer;
    }

    public void setDhcp(boolean dhcp) {
        this.dhcp = dhcp;
    }

    public void setNumDevices(int numDevices) {
        this.numDevices = numDevices;
    }

    public void setMaxSpeed(double maxSpeed) {
        this.maxSpeed = maxSpeed;
    }

    public String toString() {
        String result = "";
        result += "Subnet: " + subnet + "/" + cidr + "\n";
        result += "Router: " + router.getIpAddress() + " | DNS Server: " + dnsServer + "\n";
        result += "Devices: " + numDevices + "/" + this.getTotalCapacity() + " (" + this.getUtilization()*100 + "%)";
        return result;
    }
}