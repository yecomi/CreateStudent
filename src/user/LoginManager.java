package user;

import java.util.Scanner;
import user.UserManager;
import user.User;
import user.RegisterManager;

public class LoginManager {

    //필드에서 UserManager 변수 선언
    private UserManager um;
    private String inputId;

    //LoginManager로 userManager를 전달
    public LoginManager(UserManager um) {
        this.um = um;
    }

    //메서드 선언
    public boolean processLogin() {
        //scanner 객체 만들기
        Scanner sc = new Scanner(System.in);


        System.out.println("---로그인 시스템---");

        System.out.print("ID 입력: ");
        String inputId = sc.nextLine();
        this.inputId=inputId;

        System.out.print("pw 입력: ");
        String inputPw = sc.nextLine();

        User user = um.findUser(inputId);



        if (user != null && user.getpw().equals(inputPw)) {
            System.out.println("로그인 성공!");
            return true;
        } else {
            System.out.println("로그인 실패");
            return false;
        }
    }

    public String  getInputId(){
        return inputId;

    }



}