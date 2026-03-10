import java.util.ArrayList;

public class AllVideo {
    private class Video_User {
        Video video;
        String username;

        public Video_User(Video video, String username) {
            this.username = username;
            this.video = video;
        }
    }

    public final static ArrayList<Video_User> allVideo = new ArrayList<>();

    public void addVideo(Video NewVideo, String username) {
        allVideo.add(new Video_User(NewVideo, username));
    }

    public void ShowListVideo() {
        System.out.println("All Video");
        int i = 1;
        for (Video_User v : allVideo) {
            System.out.println(i + "." + v.video.name);
            i += 1;
        }
    }

    public void Delete_video(String name) {
        for (int i = 0; i < allVideo.size(); i++) {
            if (allVideo.get(i).video.name.equals(name)) {
                allVideo.remove(i);
                i--;
            }
        }
    }

    public void Delete_video(int index) {
        allVideo.remove(index);
    }

    public Video Find_video(String name) {
        int i;
        for (i = 0; i < AllVideo.allVideo.size(); i++) {
            if (AllVideo.allVideo.get(i).video.name.equals(name)) {
                return AllVideo.allVideo.get(i).video;
            }
        }
        return null;
    }

    public int get_size() {
        return AllVideo.allVideo.size();
    }

    public Video get_video(int index) {
        return AllVideo.allVideo.get(index).video;
    }

    public String get_video_username(int index) {
        return AllVideo.allVideo.get(index).username;
    }

    public void removeLikeByUser(SimpleUser cur){
        for (Video_User videoUser : allVideo) {
            for (int j = 0; j < videoUser.video.likedUser.size(); j++) {
                if (videoUser.video.likedUser.get(j).equals(cur)) {
                    cur.removeLikeVideo(videoUser.video);
                }
            }
        }
    }
}