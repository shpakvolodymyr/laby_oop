public class Admin extends User {
    public Admin(String username, String password) {
        super(username, password);
    }

    @Override
    public void Delete_User(String username,UserArray SystemUA,AllVideo SystemAV) {
        if (SystemUA.GetIndexUser(username) == -1) {
            System.out.println("Wrong username");
            return;
        }
        for (int i = 0; i < SystemAV.get_size(); i++) {
            if (SystemAV.get_video_username(i).equals(username)) {
                SystemAV.Delete_video(i);
                i--;
            }
        }
        SystemUA.Delete_user(username);
    }
}
