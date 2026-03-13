package game;
import com.google.gson.Gson;
import java.io.FileWriter;
import java.io.FileReader;

import com.google.gson.Gson;
import user.LoginManager;
import user.User;
import player.Player;
import user.UserManager;
import java.util.Scanner;


//객체 생성 안함
//save
public class SaveManager {
    //필드
    private static final String SAVE_FILE = "save.json";
    private Gson gson;

    //생성자
    public SaveManager() {
        gson = new Gson();
    }

    //저장메서드//공부하기
    public void saveUser(UserManager um) {

        try {
            FileWriter writer = new FileWriter(SAVE_FILE);
            gson.toJson(um, writer);
            writer.close();

            System.out.println("게임저장완료");
        } catch (Exception e) {
            System.out.println("저장실패");
            e.printStackTrace();
        }
    }

    //불러오는 메서드//로그인 했을때 아님//게임시작시 유저 전체를 가져오는 로직
    public UserManager loadUser() {
        try {

            FileReader reader = new FileReader(SAVE_FILE);
            UserManager um = gson.fromJson(reader, UserManager.class);
            reader.close();
            System.out.println("유저리스트 불러오기완료");

            return um;
            //헷갈리는게 유저매니저를 반환해야하는지 유저자체를 반환해야하는지


        } catch (Exception e) {
            System.out.println("불러오기실패");
            return new UserManager();
        }
    }

}

