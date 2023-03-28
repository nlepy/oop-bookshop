package user;

public abstract class User {
    private final String uid;
    private String username;
    private String surname;
    private Address address;

    // constructor(s)
    protected User (String uid, String username, String surname, Address address) {
        if (uid == null) {
            throw new IllegalArgumentException("UID cannot be null");
        }
        this.uid = uid;

        if (username == null) {
            throw new IllegalArgumentException("Username cannot be null");
        }
        this.username = username;

        if (surname == null) {
            throw new IllegalArgumentException("Surname cannot be null");
        }
        this.surname = surname;

        if (address == null) {
            throw new IllegalArgumentException("Address cannot be null");
        }
        this.address = address;
    }

    // getters and setters
    public String getUid() {
        return uid;
    }
    public String getUsername() {
        return username;
    }
    public void setUsername(String username) {
        this.username = username;
    }
    public String getSurname() {
        return surname;
    }
    public void setSurname(String surname) {
        this.surname = surname;
    }
    public Address getAddress() {
        return address;
    }
    public void setAddress(Address address) {
        this.address = address;
    }
}
