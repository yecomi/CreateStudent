package player;

import game.GradeRule;

public class PlayerGrade {
    //필드
    private int grade=1;
    private int semester=1;

    //생성자
    public PlayerGrade(){
        grade =1;
        semester=1;
    }
    public int getGrade(){
        return grade;
    }
    public int getSemester(){
        return semester;
    }

    public void nextSession(){
        if(getSemester()==1) {
            semester++;
        }
        else{
            semester--;
            grade++;
        }

    }
}
