public class OfficeNetwork {
    public static void main(String[] args) {
        Network labNet = new Network();
        Router officeRouter = new Router("10.20.0.1");
        Network officeNet = new Network("10.20.0.0", 24, officeRouter, officeRouter.getIpAddress(), true, 120, 2500);
        Network teleworkNet = new Network("192.168.8.0", 46);
        Network invalidTest = new Network("invalid string", 456);

        System.out.println(labNet);
        System.out.println(officeNet);
        System.out.println(Network.getNumNetworks());
        System.out.println(officeNet.getUtilization());
        officeNet.setNumDevices(240);
        System.out.println(officeNet.getUtilization());
        System.out.println(teleworkNet);
    }
}