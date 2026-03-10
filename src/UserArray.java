import java.util.ArrayList;
import java.util.Scanner;

public class UserArray {
    public ArrayList<Admin> AllAdmin = new ArrayList<>();
    public ArrayList<SimpleUser> AllSimpleUser = new ArrayList<>();

    public Scanner sc = new Scanner(System.in);

    public int getSimpleUsersSize() {
        return AllSimpleUser.size();
    }

    public int getAdminsSize() {
        return AllAdmin.size();
    }

    public Admin SingInAdmin() {
        System.out.println("Write the name of Admin account");
        String username = sc.nextLine();
        for (Admin admin : AllAdmin) {
            if (admin.username.equals(username)) {
                System.out.println("write the password");
                String password = sc.nextLine();
                while (!(admin.password.equals(password))) {
                    System.out.println("wrong password,try again");
                    password = sc.nextLine();
                }
                return admin;
            }
        }
        System.out.println("Account not found, try another name");
        return null;
    }

    public void register_admin() {
        System.out.println("Write the name");
        String username = sc.nextLine();
        System.out.println("Write the password");
        String password = sc.nextLine();
        AllAdmin.add(new Admin(username, password));
    }

    public void register_simple_user() {
        System.out.println("Write the name");
        String username = sc.nextLine();
        System.out.println("Write the password");
        String password = sc.nextLine();
        AllSimpleUser.add(new SimpleUser(username, password));
    }

    public int GetIndexUser(String names) {
        int i;
        for (i = 0; i < AllSimpleUser.size(); i++) {
            if (AllSimpleUser.get(i).username.equals(names)) {
                return i;
            }
        }
        return -1;
    }

    public SimpleUser SingInSimpleUser() {
        System.out.println("Write the name of simple user account");
        String username = sc.nextLine();
        for (SimpleUser simpleuser : AllSimpleUser) {
            if (simpleuser.username.equals(username)) {
                System.out.println("write the password");
                String password = sc.nextLine();
                while (!(simpleuser.password.equals(password))) {
                    System.out.println("wrong password,try again");
                    password = sc.nextLine();
                }
                return simpleuser;
            }
        }
        System.out.println("Account not found, try another name");
        return null;
    }

    public String getSimpleUserPassword(String username) {
        for (SimpleUser simpleUser : AllSimpleUser) {
            if (simpleUser.username.equals(username)) {
                return simpleUser.password;
            }
        }
        return null;
    }

    public void Delete_user(String username,UserArray SystemUA,AllVideo SystemAV) {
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
        int index=GetIndexUser(username);
        SystemAV.removeLikeByUser(AllSimpleUser.get(index));
        AllSimpleUser.remove(index);
    }
}
