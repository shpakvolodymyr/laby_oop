import java.util.ArrayList;
import java.util.Scanner;

public class SimpleUser extends User{
    private final ArrayList<Video> uploaded_video;

    public Scanner sc = new Scanner(System.in);

    public SimpleUser(String username, String password) {
        super(username, password);
        this.uploaded_video = new ArrayList<>();
    }

    public void upload_video(AllVideo SystemAV, VideoService SystemVS) {
        Video v = SystemVS.CreateVideo();
        this.uploaded_video.add(v);
        SystemAV.addVideo(v, username);
    }

    public void ShowVideoFromUser() {
        System.out.println("All Video from user");
        int j = 1;
        for (Video v : this.uploaded_video) {
            System.out.println(j + "." + v.name);
            j = j + 1;
        }
    }

    private int GetIndexVideo(String nameVideo) {
        int i;
        int size = this.uploaded_video.size();
        for (i = 0; i < size; i++) {
            if (this.uploaded_video.get(i).name.equals(nameVideo)) {
                return i;
            }
        }
        return -1;
    }

    public void DeleteVideoUSer(String nameVideo, AllVideo SystemAV) {
        int j = this.GetIndexVideo(nameVideo);
        this.uploaded_video.remove(j);
        SystemAV.Delete_video(nameVideo);
    }

    @Override
    public void Delete_User(String username, UserArray SystemUA, AllVideo SystemAV) {
        if (SystemUA.GetIndexUser(username) == -1) {
            System.out.println("Wrong username");
            return;
        }
        while (!sc.nextLine().equals(SystemUA.getSimpleUserPassword(username))) {
            System.out.println("Wrong password");
        }
        SystemUA.Delete_user(username,SystemUA,SystemAV);
    }

    public void likeVideo(Video v){
        v.addLike(this);
    }

    public void removeLikeVideo(Video v){
        v.removeLike(this);
    }
}
