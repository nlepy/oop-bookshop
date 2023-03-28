package user;

/**
 * Represents a UK address.
 * @param houseNumber a positive integer representing the house number
 * @param street      the name of the street
 * @param city        the name of the city
 * @param postcode    the postcode of the address
 */
public class Address {
    private final short houseNumber;
    private final String street;
    private final String city;
    private final String postcode;

    public short getHouseNumber() {
        return houseNumber;
    }
    public String getStreet() {
        return street;
    }
    public String getCity() {
        return city;
    }
    public String getPostcode() {
        return postcode;
    }

    // constructor(s)
    public Address (short houseNumber, String street, String postcode, String city) {
        if (houseNumber < 1) {
            throw new IllegalArgumentException("Street number cannot be less than 1");
        }
        this.houseNumber = houseNumber;

        if (street == null) {
            throw new IllegalArgumentException("Street cannot be null");
        }
        this.street = street;

        if (city == null) {
            throw new IllegalArgumentException("City cannot be null");
        }
        this.city = city;

        if (postcode == null) {
            throw new IllegalArgumentException("Postcode cannot be null");
        }
        postcode = postcode.toUpperCase(); // convert to uppercase (for consistency)
        if (!postcode.matches("[A-Z]{1,2}\\d{1,2} \\d[A-Z]{1,2}")) {
            throw new IllegalArgumentException("Postcode \""+postcode+"\" does not match the UK postcode format");
        }
        this.postcode = postcode;
    }

    @Override
	public String toString() {
        return houseNumber + " " + street + ", " + city + ", " + postcode;
    }

    // *** TESTING *** //
    public static void main(String[] args) {
        Address test = new Address((short) 34, "Station Rd", "Harrow", "HA1 2SQ");
        System.out.println(test);
    }
}