package game;
import java.util.Scanner;
import user.RegisterManager;
import user.User;
import user.UserManager;
import user.LoginManager;
import player.Player;
import player.PlayerStats;
import event.EventManager;
import event.Event;
import game.SaveManager;


//게임 흐름담당
public class GameManager {

    //필드에 UserManager 변수 선언
    private UserManager um;
    private RegisterManager rm;
    private SaveManager sv;
    private int semester=1;

    //생성자 정의
    public GameManager() {
        //userManager 객체 생성
        this.um = new UserManager();
        this.rm= new RegisterManager(this.um);
        this.sv=new SaveManager();

        //GameManager 안의um에도 직접 전달해주어야함
    }

    //메서드-시작하는 역활
    public boolean start() {

        Scanner sc = new Scanner(System.in);

        um=sv.loadUser();

        System.out.println("로그인/회원가입중 선택");
        String input = sc.nextLine();

        if (input.equals("회원가입")) {
                RegisterManager rg = new RegisterManager(um);
                rg.processRegister();

                System.out.println("닉네임을 입력해주세요");
                String nickname = sc.nextLine();

                User user = um.getLastUser();
                Player player = new Player(nickname);
                user.setPlayer(player);

                sv.saveUser(um);
                EventManager em = new EventManager(player,sv);

                GradeRule gr= new GradeRule(player);
                System.out.println("ㅡㅡㅡㅡㅡㅡ게임시작ㅡㅡㅡㅡㅡㅡ");
                em.runEvent();



        } else if (input.equals("로그인")) {
                LoginManager lm = new LoginManager(um);
                boolean loginResult =lm.processLogin();
                if(loginResult){
                    reStart(lm.getInputId());
                }

        } else
            System.out.println("다시입력해주세요");
        return false;
    }

    public void reStart(String inputId){

        //um= sv.loadUser();  //저장된 유저들 불러오기
        User user = um.findUser(inputId);

        if(user !=null){
            Player player = user.getPlayer();
            EventManager em = new EventManager(player,sv);
            System.out.println("게임재시작");
            em.runEvent();
        }

    }


}