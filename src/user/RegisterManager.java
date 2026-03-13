package user;
import java.util.Scanner;


public class RegisterManager {

    private UserManager um;//이건 선언만 한거지 생성한게 아님

    public RegisterManager(UserManager userManager) {
        this.um = userManager;

    }

    //반환형 true/false
    public boolean processRegister(){
        Scanner sc= new Scanner(System.in);

        System.out.println("-------회원가입시스템------");
        System.out.print("id: ");
        String id= sc.nextLine();
        System.out.print("pw: ");
        String pw = sc.nextLine();

        //중복체크ㅡ
        if(um.findUser(id)!=null){
            System.out.println("이미존재하는 아이디입니다.");
            return false;
        }else {
            User newUser = new User(id, pw);
            um.registerUser(newUser);
            System.out.println("회원가입이 완료되었습니다");
            //PlayerManager 객체 생성X->GameManager가 흐름을 관리해야하기에 nickname 입력이라는 흐름도 GameManager가 관리
            return true;
        }
    }


}
