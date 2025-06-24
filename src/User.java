public abstract class User {
    protected String email;
    protected String password;
    protected String name;

    public User(String email, String password, String name) {
        this.email = email;
        this.password = password;
        this.name = name;
    }

    public String getEmail() {
        return email;
    }
    public String getPassword() {
        return password;
    }
    public String getName() {
        return name;
    }
    public boolean authenticate(String email, String password) {
        return this.password.equals(password);
    }
    public boolean verifyLogin(String email, String Password) throws InvalidLoginException {
        if (!this.email.equals(email) || !this.password.equals(Password)) {
            throw new InvalidLoginException("Invalid username or password.");
        }
        return true;
    }

    public abstract void displayMenu();
}