public class Staff extends UserBase implements Authenticatable {
    private String password;

    public Staff(String staffId, String name, String password) {
        super(staffId, name);
        this.password = password;
    }

    @Override
    public boolean authenticate(String password) {
        return this.password.equals(password);
    }

    public String getPassword() {
        return password;
    }
}