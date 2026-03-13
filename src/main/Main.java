package main;
import java.util.Scanner;

import user.LoginManager;
import user.RegisterManager;
import game.GameManager;

//호출만 로
public class Main {
    public static void main(String[] args) {
        //GameManager 객체생성후 호출
        GameManager gm = new GameManager();
        gm.start();

    }
}