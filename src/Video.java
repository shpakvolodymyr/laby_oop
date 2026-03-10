import java.util.ArrayList;

public class Video implements Likeable {
    String name;
    String content;
    int views;
    int likes;
    public final ArrayList<SimpleUser> likedUser;

    public Video(String name, String content, int views, int likes) {
        this.name = name;
        this.views = views;
        this.likes = likes;
        this.content = content;
        this.likedUser = new ArrayList<>();
    }

    public void addViews(){
        this.views++;
    }

    @Override
    public void addLike(SimpleUser cur) {
        this.likedUser.add(cur);
        this.likes += 1;
    }

    @Override
    public void removeLike(SimpleUser cur) {
        int index = this.User_like(cur);
        this.likedUser.remove(index);
        this.likes -= 1;
    }

    @Override
    public int User_like(SimpleUser cur) {
        int i;
        for (i = 0; i < this.likedUser.size(); i++) {
            if (this.likedUser.get(i).equals(cur)) {
                return i;
            }
        }
        return -1;
    }
}
