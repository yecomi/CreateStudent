package player;

import player.Player;
import game.GameManager;

//순수 데이터 클래스
public class PlayerStats {
    //필드
    private int intellect=0;
    private int coding=0;
    private int social=0;
    private int mental=0;
    private int end=0;
    //생성자
    public PlayerStats(){
        intellect = 0;
        coding = 0;
        social=0;
        mental=0;
        end = 0;
    }
   public void increaseStat(String type, int amount) {

       switch (type) {
           case "INT":
               intellect += amount;
               break;
           case "COD":
               coding += amount;
               break;
           case "SOC":
               social += amount;
               break;
           case "MEN":
               mental += amount;
               break;
           case "END":
               end+=amount;
               System.out.println("게임종료");
               System.exit(0);

       }
       System.out.println("\n");
       System.out.println(type + "+" + amount);
       //printCurrentStats();
   }
   public void printCurrentStats(){
        System.out.println("\n\n현재스택->\n"
                +"INT: "+intellect+"\n"
                +"COD: "+coding+"\n"
                +"SOC: "+social+"\n"
                +"MEN: "+mental);
        System.out.println("ㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡ");
   }

   public String getTopStats(){
       int max=intellect;
       String name = "INT";

       if(coding>max){
           max=coding;
           name="COD";
       }
       if(social>max){
           max=social;
           name="SOC";
       }

       if(mental>max){
           max=coding;
           name="MEN";
       }

       return name;
    }

}