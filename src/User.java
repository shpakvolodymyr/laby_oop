public abstract class User {
    String password;
    String username;

    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public abstract void Delete_User(String username,UserArray SystemUA,AllVideo SystemAV);
}