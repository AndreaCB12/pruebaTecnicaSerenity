package serenity.global.data;

public class TestUserData {
    private final String id;
    private final String username;
    private final String password;
    private final String firstName;
    private final String lastName;
    private final String postalCode;
    private final String product1;
    private final String product2;
    public TestUserData(
            String id,
            String username,
            String password,
            String firstName,
            String lastName,
            String postalCode,
            String product1,
            String product2) {

        this.id = id;
        this.username = username;
        this.password = password;
        this.firstName = firstName;
        this.lastName = lastName;
        this.postalCode = postalCode;
        this.product1 = product1;
        this.product2 = product2;
    }

    public String getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getPostalCode() {
        return postalCode;
    }

    public String getProduct1() {
        return product1;
    }

    public String getProduct2() {
        return product2;
    }
}
