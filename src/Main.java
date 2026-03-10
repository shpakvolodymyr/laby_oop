import java.util.Scanner;

public class Main {
    static class State {
        SimpleUser curSimpleUser = null;
        Admin currentAdmin = null;
        boolean admin = false;
        boolean simpleUser = false;
        boolean noUser = true;
        boolean run = true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        AllVideo SystemAV = new AllVideo();
        VideoService SystemVS = new VideoService();
        UserArray SystemUA = new UserArray();
        State state = new State();

        chooseStartRole(sc, state);

        while (state.run) {
            if (state.simpleUser) {
                handleSimpleUser(sc, SystemAV, SystemUA, state, SystemVS);
            }
            if (state.admin) {
                handleAdmin(sc, SystemAV, SystemUA, state, SystemVS);
            }
            if (state.noUser) {
                handleNoUser(sc, SystemAV, SystemUA, state);
            }
        }
    }

    static void chooseStartRole(Scanner sc, State state) {
        int choice;
        System.out.println("Menu");
        System.out.println("Admin or simple user account?");
        System.out.println("1.Admin");
        System.out.println("2.Simple User");
        System.out.println("3.No user");
        while (true) {
            if (sc.hasNextInt()) {
                choice = sc.nextInt();
                sc.nextLine();
                switch (choice) {
                    case 1:
                        System.out.println("welcome to admin account");
                        state.admin = true;
                        state.noUser = false;
                        state.simpleUser = false;
                        return;
                    case 2:
                        System.out.println("welcome to simple user account");
                        state.simpleUser = true;
                        state.noUser = false;
                        state.admin = false;
                        return;
                    case 3:
                        System.out.println("welcome to no user account");
                        state.noUser = true;
                        state.admin = false;
                        state.simpleUser = false;
                        return;
                    default:
                        System.out.println("Incorrect input,try again");
                        break;
                }
            } else {
                System.out.println("Incorrect input,try again");
                sc.next();
            }
        }
    }

    static void handleSimpleUser(Scanner sc, AllVideo SystemAV, UserArray SystemUA, State state, VideoService SystemVS) {
        int choice;
        String username;
        String nameVideo;
        System.out.println("Menu");
        System.out.println("1.Log in to simple user account");
        System.out.println("2.Register simple user account");
        System.out.println("3.Upload video");
        System.out.println("4.Delete video");
        System.out.println("5.Show list video");
        System.out.println("6.See video");
        System.out.println("7.Log out from account");
        System.out.println("8.Switch to admin account");
        System.out.println("9.Delete Account");
        System.out.println("10.Stop run");
        System.out.println("Choice the function please");
        if (sc.hasNextInt()) {
            choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    if (SystemUA.getSimpleUsersSize() == 0) {
                        System.out.println("No account, create him please");
                        break;
                    }
                    state.curSimpleUser = SystemUA.SingInSimpleUser();
                    break;
                case 2:
                    SystemUA.register_simple_user();
                    break;
                case 3:
                    if (state.curSimpleUser == null) {
                        System.out.println("Log in account please");
                        break;
                    }
                    state.curSimpleUser.upload_video(SystemAV, SystemVS);
                    break;
                case 4:
                    if (state.curSimpleUser == null) {
                        System.out.println("Log in account please");
                        break;
                    }
                    state.curSimpleUser.ShowVideoFromUser();
                    System.out.println("Write the name of video");
                    nameVideo = sc.nextLine();
                    state.curSimpleUser.DeleteVideoUSer(nameVideo, SystemAV);
                    break;
                case 5:
                    if (SystemAV.get_size() == 0) {
                        System.out.println("No one video");
                        break;
                    }
                    SystemAV.ShowListVideo();
                    break;
                case 6:
                    if (SystemAV.get_size() == 0) {
                        System.out.println("No have Video");
                        break;
                    }
                    Video v;
                    System.out.println("write the name of video or index of video");
                    if (sc.hasNextInt()) {
                        int index = sc.nextInt();
                        SystemVS.SeeVideo(index,SystemAV);
                        v = SystemAV.get_video(index);
                    } else {
                        nameVideo = sc.nextLine();
                        SystemVS.SeeVideo(nameVideo,SystemAV);
                        v = SystemAV.Find_video(nameVideo);
                    }
                    if (v.User_like(state.curSimpleUser) != -1) {
                        System.out.println("Want to remove like?\n1.Yes\n2.No");
                        if (sc.hasNextInt()) {
                            choice = sc.nextInt();
                            sc.nextLine();
                            if (choice == 1) {
                                state.curSimpleUser.removeLikeVideo(v);
                            }
                        } else {
                            System.out.println("Incorrect input,try again");
                            sc.next();
                        }
                    } else {
                        System.out.println("Want to like?\n1.Yes\n2.No");
                        if (sc.hasNextInt()) {
                            choice = sc.nextInt();
                            sc.nextLine();
                            if (choice == 1) {
                                state.curSimpleUser.likeVideo(v);
                            }
                        } else {
                            System.out.println("Incorrect input,try again");
                            sc.next();
                        }
                    }
                    break;
                case 7:
                    state.simpleUser = false;
                    state.noUser = true;
                    state.curSimpleUser = null;
                    break;
                case 8:
                    state.currentAdmin = SystemUA.SingInAdmin();
                    state.simpleUser = false;
                    state.admin = true;
                    break;
                case 9:
                    System.out.println("Write the username");
                    username = sc.nextLine();
                    state.curSimpleUser.Delete_User(username, SystemUA, SystemAV);
                    break;
                case 10:
                    state.run = false;
                    break;
                default:
                    System.out.println("Incorrect input,try again");
                    break;
            }
        } else {
            System.out.println("Incorrect input,try again");
            sc.next();
        }
    }

    static void handleAdmin(Scanner sc, AllVideo SystemAV, UserArray SystemUA, State state, VideoService SystemVS) {
        int choice;
        String nameVideo, username;
        System.out.println("Menu");
        System.out.println("1.Log in to admin account");
        System.out.println("2.Register admin account");
        System.out.println("3.Delete video");
        System.out.println("4.Show list of video");
        System.out.println("5.See video");
        System.out.println("6.Log out from account");
        System.out.println("7.Switch to simple user account");
        System.out.println("8.Delete user account");
        System.out.println("9.Stop run");
        System.out.println("Choice the function please");
        if (sc.hasNextInt()) {
            choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    if (SystemUA.getAdminsSize() == 0) {
                        System.out.println("No account, create him please");
                        break;
                    }
                    state.currentAdmin = SystemUA.SingInAdmin();
                    break;
                case 2:
                    SystemUA.register_admin();
                    break;
                case 3:
                    if (SystemAV.get_size() == 0) {
                        System.out.println("No video exists");
                        break;
                    }
                    System.out.println("Write the name of video");
                    nameVideo = sc.nextLine();
                    SystemAV.Delete_video(nameVideo);
                    break;
                case 4:
                    if (SystemAV.get_size() == 0) {
                        System.out.println("No video exists");
                        break;
                    }
                    SystemAV.ShowListVideo();
                    break;
                case 5:
                    if (SystemAV.get_size() == 0) {
                        System.out.println("No Video exists");
                        break;
                    }
                    System.out.println("write the name of video");
                    nameVideo = sc.nextLine();
                    SystemVS.SeeVideo(nameVideo,SystemAV);
                    break;
                case 6:
                    state.admin = false;
                    state.noUser = true;
                    state.currentAdmin = null;
                    break;
                case 7:
                    state.curSimpleUser = SystemUA.SingInSimpleUser();
                    state.currentAdmin = null;
                    state.simpleUser = true;
                    state.admin = false;
                    break;
                case 8:
                    System.out.println("Write the username");
                    username = sc.nextLine();
                    state.currentAdmin.Delete_User(username, SystemUA, SystemAV);
                    break;
                case 9:
                    state.run = false;
                    break;
                default:
                    System.out.println("Incorrect input,try again");
                    break;
            }
        } else {
            System.out.println("Incorrect input,try again");
            sc.next();
        }
    }

    static void handleNoUser(Scanner sc, AllVideo SystemAV, UserArray SystemUA, State state) {
        int choice;
        String nameVideo;
        System.out.println("Menu");
        System.out.println("1.Register admin account");
        System.out.println("2.Log in admin account");
        System.out.println("3.Register simple user account");
        System.out.println("4.Log in simple user account");
        System.out.println("5.Show list of video");
        System.out.println("6.See video");
        System.out.println("7.Stop the program");
        System.out.println("Choice the function please");
        if (sc.hasNextInt()) {
            choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    SystemUA.register_admin();
                    break;
                case 2:
                    if (SystemUA.getAdminsSize() == 0) {
                        System.out.println("No account, create him please");
                        break;
                    }
                    state.currentAdmin = SystemUA.SingInAdmin();
                    state.admin = true;
                    state.noUser = false;
                    break;
                case 3:
                    SystemUA.register_simple_user();
                    break;
                case 4:
                    if (SystemUA.getSimpleUsersSize() == 0) {
                        System.out.println("No account, create him please");
                        break;
                    }
                    state.curSimpleUser = SystemUA.SingInSimpleUser();
                    state.simpleUser = true;
                    state.noUser = false;
                    break;
                case 5:
                    SystemAV.ShowListVideo();
                    break;
                case 6:
                    if (SystemAV.get_size() == 0) {
                        System.out.println("No have Video");
                        break;
                    }
                    VideoService for_no_user=new VideoService(){
                        @Override
                        public void SeeVideo(String nameVideo,AllVideo SystemAV) {
                            Video v=SystemAV.Find_video(nameVideo);
                            System.out.println("Name:" + v.name + "\n" + v.content + "\nviews " + v.views + " likes: " + v.likes);
                        }

                        @Override
                        public void SeeVideo(int index, AllVideo SystemAV) {
                            Video v = SystemAV.get_video(index);
                            System.out.println("Name:" + v.name + "\n" + v.content + "\nviews " + v.views + " likes: " + v.likes);
                        }
                    };
                    System.out.println("write the name of video");
                    nameVideo = sc.nextLine();
                    for_no_user.SeeVideo(nameVideo,SystemAV);
                    break;
                case 7:
                    state.run = false;
                    break;
                default:
                    System.out.println("Incorrect input,try again");
                    break;
            }
        } else {
            System.out.println("Incorrect input,try again");
            sc.next();
        }
    }
}