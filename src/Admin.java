public class Admin extends User {
    public Admin(String username, String password) {
        super(username, password);
    }

    @Override
    public void Delete_User(String username,UserArray SystemUA,AllVideo SystemAV) {
        SystemUA.Delete_user(username,SystemUA,SystemAV);
    }
}
