package event;

import player.Player;

public class RandomEvent extends Event{

    public RandomEvent(Player player){
        super(player);
    }

    //랜덤스토리 스토리 라인
    @Override
    protected void story(){
        System.out.println("돌발상황발생!!!");
    }

    //확률계산루프로 그때의 스탯값 계산 바탕으로 돌발상황만들기
    public void random1(){};
    public void random2(){};
    public void random3(){};
    public void random4(){};

}
