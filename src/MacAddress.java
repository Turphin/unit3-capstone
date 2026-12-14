import java.util.HexFormat;

public class MacAddress {
    private HexFormat macAddress;
    public MacAddress(String mac) {
        if (mac.length() == 12) {}
        if (mac.length() == 17)
        macAddress = HexFormat.ofDelimiter(mac).withUpperCase();
    }
}
