package event;

import game.GameManager;
import player.Player;
import player.PlayerStats;

import java.util.List;

//추상클래스로 선언
//EvenManager가 호출하면
public abstract class Event {
    //필드
    protected Player player;
    private List<Story> storyList;

    //생성자
    public Event(Player player){
        this.player=player;
    }

    //템플릿 메서드( 공통 실행 구조) final 공부
    public final void run(){
        showStart();
        story();//실행해야 하는 함수 이름으로 많이 씀
        showEnd();
    }
    private void showStart(){
        System.out.println("ㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡ");
    }
    private void showEnd(){
        System.out.println("ㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡ");
    }

    //자식이 무조건 구현해야 하는 메서드
    protected abstract void story();

}


