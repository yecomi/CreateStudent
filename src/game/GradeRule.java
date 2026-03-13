package game;

import event.Exam;
import player.Player;
import player.PlayerGrade;
import player.PlayerStats;

import java.util.List;
import java.util.Scanner;

public class GradeRule {

    private Player player;
    private List<Exam> examList;
    //생성자
    public GradeRule(Player player){
        this.player= player;
    }
    //메서드

    public String loadExamKey (){
        String examKey=player.getStats().getTopStats();
        return examKey;
    }
}
