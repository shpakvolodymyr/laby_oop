import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        AllVideo SystemAV = new AllVideo();
        Video SystemV = new Video("0", "0", 0, 0);
        UserArray SystemUA = new UserArray();


        int choice;
        SimpleUser currentUser = null;
        Admin currentAdmin = null;
        String username;
        boolean admin = false;
        boolean simple_user = false;
        boolean no_user = true;
        boolean run = true;
        String nameVideo;
        System.out.println("Menu");
        System.out.println("Admin or simple user account?");
        System.out.println("1.Admin");
        System.out.println("2.Simple User");
        System.out.println("3.No user");

        leave:
        while (true) {
            if (sc.hasNextInt()) {
                choice = sc.nextInt();
                sc.nextLine();
                switch (choice) {
                    case 1:
                        System.out.println("welcome to admin account");
                        admin = true;
                        no_user = false;
                        simple_user = false;
                        break leave;
                    case 2:
                        System.out.println("welcome to simple user account");
                        simple_user = true;
                        no_user = false;
                        admin = false;
                        break leave;
                    case 3:
                        System.out.println("welcome to no user account");
                        no_user = true;
                        admin = false;
                        simple_user = false;
                        break leave;
                    default:
                        System.out.println("Incorrect input,try again");
                        break;
                }
            } else {
                System.out.println("Incorrect input,try again");
                sc.next();
            }
        }


        while (run) {
            if (simple_user) {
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
                            currentUser = SystemUA.SingInSimpleUser();
                            break;
                        case 2:
                            SystemUA.register_simple_user();
                            break;
                        case 3:
                            if (currentUser == null) {
                                System.out.println("Log in account please");
                                break;
                            }
                            currentUser.upload_video(SystemAV,SystemV);
                            break;
                        case 4:
                            if (currentUser == null) {
                                System.out.println("Log in account please");
                                break;
                            }
                            currentUser.ShowVideoFromUser();
                            System.out.println("Write the name of video");
                            nameVideo = sc.nextLine();
                            currentUser.DeleteVideoUSer(nameVideo, SystemAV);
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
                            System.out.println("write the name of video or index of video");
                            if(sc.hasNextInt()){
                                int index=sc.nextInt();
                                SystemV.SeeVideo(index,currentUser,currentAdmin,SystemAV);
                                break;
                            }
                            nameVideo = sc.nextLine();
                            SystemV.SeeVideo(SystemAV.Find_video(nameVideo), currentUser,currentAdmin);
                            break;
                        case 7:
                            simple_user = false;
                            no_user = true;
                            currentUser = null;
                            break;
                        case 8:
                            currentAdmin = SystemUA.SingInAdmin();
                            simple_user = false;
                            admin = true;
                            break;
                        case 9:
                            System.out.println("Write the username");
                            username = sc.nextLine();
                            currentUser.Delete_User(username, SystemUA, SystemAV);
                            break;
                        case 10:
                            run = false;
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


            if (admin) {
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
                            currentAdmin = SystemUA.SingInAdmin();
                            break;
                        case 2:
                            SystemUA.register_simple_user();
                            break;
                        case 3:
                            if (SystemAV.get_size() == 0) {
                                System.out.println("No video exists");
                                break;
                            }
                            System.out.println("Write the name of video");
                            nameVideo = sc.nextLine();
                            SystemAV.Delete_video(nameVideo);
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
                            SystemV.SeeVideo(SystemAV.Find_video(nameVideo), currentUser, currentAdmin);
                            break;
                        case 6:
                            admin = false;
                            no_user = true;
                            currentAdmin = null;
                            break;
                        case 7:
                            currentUser = SystemUA.SingInSimpleUser();
                            currentAdmin = null;
                            simple_user = true;
                            admin = false;
                            break;
                        case 8:
                            System.out.println("Write the username");
                            username = sc.nextLine();
                            currentAdmin.Delete_User(username, SystemUA, SystemAV);
                            break;
                        case 9:
                            run = false;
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

            if (no_user) {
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
                            currentAdmin = SystemUA.SingInAdmin();
                            admin = true;
                            no_user = false;
                            break;
                        case 3:
                            SystemUA.register_simple_user();
                            break;
                        case 4:
                            if (SystemUA.getSimpleUsersSize() == 0) {
                                System.out.println("No account, create him please");
                                break;
                            }
                            currentUser = SystemUA.SingInSimpleUser();
                            simple_user = true;
                            no_user = false;
                            break;
                        case 5:
                            SystemAV.ShowListVideo();
                            break;
                        case 6:
                            if (SystemAV.get_size() == 0) {
                                System.out.println("No have Video");
                                break;
                            }
                            System.out.println("write the name of video");
                            nameVideo = sc.nextLine();
                            SystemV.SeeVideo(SystemAV.Find_video(nameVideo), currentUser, currentAdmin);
                            break;
                        case 7:
                            run = false;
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
    }
}
