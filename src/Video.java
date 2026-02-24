import java.util.Scanner;
import java.util.Random;

public class Video {
    String name;
    String content;
    int views;
    int likes;

    static Scanner sc = new Scanner(System.in);
    static Random rand = new Random();

    public Video(String name, String content, int views, int likes) {
        this.name = name;
        this.views = views;
        this.likes = likes;
        this.content = content;
    }

    public Video CreateVideo() {
        System.out.println("Write name of video");
        String name = sc.nextLine();
        System.out.println("Write content of video");
        String content = sc.nextLine();
        int views = rand.nextInt(500) + 1;
        int likes = rand.nextInt(200) + 1;
        return new Video(name, content, views, likes);
    }

    public void SeeVideo(Video v,SimpleUser currentUser,Admin currentAdmin) {
        if (currentUser!=null||currentAdmin!=null) {
            v.views += 1;
        }
        System.out.println("Name:" + v.name + "\n" + v.content + "\nviews " + v.views + " likes: " + v.likes);
    }

    public void SeeVideo(int index, SimpleUser currentUser,Admin currentAdmin, AllVideo SystemAV) {
        Video v = SystemAV.get_video(index);
        if (currentUser!=null||currentAdmin!=null) {
            v.views += 1;
        }
        System.out.println("Name:" + v.name + "\n" + v.content + "\nviews " + v.views + " likes: " + v.likes);
    }
}
