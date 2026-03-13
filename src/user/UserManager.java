package user;

//얘네는 객체를 가진다긴 보단 약간 그 위의 빈공간을 가지는 느낌? 필드와 생성자가 없는 코드 아닌가?

import  user.User;
import user.RegisterManager;
import game.GameManager;


public class UserManager {

    private User[] users = new User[100];
    private int count = 0;

    public void registerUser(User user) {
        users[count++] = user;
    }


    //로그인할때 로직
    public User findUser(String InputId) {
        for (int i = 0; i < count; i++) {
            if (users[i].getId().equals(InputId)) {
                return users[i];
            }
        }
        return null;
    }
    public User getLastUser(){
        return users[count-1];
    };
}


