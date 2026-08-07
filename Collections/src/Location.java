public class Location {
    private String address;
    private double latitude;
    private double longitude;
    public Location(String address, double latitude, double longitude) {
        this.address = address;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    public boolean exists(double lat, double lon, double radius) {
        double distance = (lat - latitude) * (lat - latitude) + (lon - longitude) * (lon - longitude);
        return distance <= radius * radius;
    }

    public String getAddress() {
        return address;
    }

    public double getLatitude() {
        return latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    @Override
    public String toString() {
        return address + " [ latitude: " + latitude + ", longitude: " + longitude + " ]";
    }
}
