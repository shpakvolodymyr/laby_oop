import java.util.Scanner;
import java.util.Random;

public class VideoService {
    static Scanner sc = new Scanner(System.in);
    static Random rand = new Random();

    public Video CreateVideo() {
        System.out.println("Write name of video");
        String name = sc.nextLine();
        System.out.println("Write content of video");
        String content = sc.nextLine();
        int views = rand.nextInt(500) + 1;
        int likes = rand.nextInt(200) + 1;
        return new Video(name, content, views, likes);
    }

    public void SeeVideo(String nameVideo,AllVideo SystemAV) {
        Video v=SystemAV.Find_video(nameVideo);
        v.addViews();
        System.out.println("Name:" + v.name + "\n" + v.content + "\nviews " + v.views + " likes: " + v.likes);
    }

    public void SeeVideo(int index, AllVideo SystemAV) {
        Video v = SystemAV.get_video(index);
        v.addViews();
        System.out.println("Name:" + v.name + "\n" + v.content + "\nviews " + v.views + " likes: " + v.likes);
    }
}
