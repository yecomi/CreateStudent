package event;

import event.Event;
import game.GradeRule;
import game.SaveManager;
import player.Player;
import game.GameManager;
import event.GeneralEvent;
import player.PlayerGrade;
import game.GradeRule;


import java.util.ArrayList;
import java.util.List;


//이벤트 관리 담당
public class EventManager {

    //필드
    private Player player;
    private List<Event> eventList;
    private boolean gameRunning = true;


    //생성자
    public EventManager(Player player, SaveManager sv) {
        this.player = player;

        eventList = new ArrayList<>();
        eventList.add(new GeneralEvent(player,sv));//다형성(general이 event를 상속받았기 떄문에 가능)
        //eventList.add(new RandomEvent(player));

    }
    //게임시작후 시작되는 메소드
    public void runEvent(){
        GradeRule gradeRule = new GradeRule(player);
        Exam exam = new Exam(gradeRule,player);
        do {
            System.out.println( player.getGrade() + "학년" + player.getSemester()+ "학기가 시작되었습니다.");
            for(Event event : eventList){
                event.run();
                if(!gameRunning) return;
            }
            exam.loadExams();
            boolean result=exam.runExam();
            if(result){
                System.out.println("정답입니다.");
            }
            else{
                System.out.println("학사경고");
                player.downHeart();
            }
            System.out.println("ㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡ");
            upDateSession();
        } while(!(player.getGrade()==5&&player.getSemester()==1));
        System.out.println("졸업에 성공하셨습니다.");
    }

    public void upDateSession(){
        player.nextSession();
    }

    public void stopGame(){
        gameRunning = false;
    }

}


//    실행순서담당
//    abstract 이 붙은 클래스는 직접new를 할수 없다
//    Event event =new Event(player);
//    그렇기에 부모타입으로 선언하고 자식객체를 사용하면 된다//public void runEvent(){
//객체 생성 후
//GeneralEvent ge = new GeneralEvent(player);
// RandomEvent re = new RandomEvent(player);
//스토리 메서드 오버라이드
// ge.story();
//}
