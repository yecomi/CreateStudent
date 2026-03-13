package player;

public class Player {
    //필드구조
    private String nickname;
    private int heart=100;
    private PlayerStats stats;
    private PlayerGrade session;

    //기본 생성자
    public Player(){//Gson이 사용할 생성자
        this("default");}//

    //생성자
    public Player(String nickname){
        this.nickname=nickname;
        this.stats=new PlayerStats();//한번만 생성하고
        this.session= new PlayerGrade();
    }
    //메서드
    //주는거: Getter: 값을 가져오는 메서드:: 헷갈리지 않기//return 있음,매개변수X
    public String getNickname(){
        return nickname;
    }
    //약간 가지고 오는거는 필드에 선언해두고 메서드를 이용하는듯 생성을 하는게 아니라
    //앞으로도 가지고 오는것 정도는 기본 정보? player 클래스에 넣어도 됨
    public PlayerStats getStats(){
        return stats;
    }
    public int getGrade(){return session.getGrade();}
    public int getSemester(){return session.getSemester();}
    //정답이면 ++, 틀리면 학사경고

    //public void setGrade(boolean input){
    //    session.updateGrade(input);
    //}
    public void nextSession(){
        session.nextSession();
    }

    public void downHeart(){
        heart=heart-34;
        System.out.println("-heart : "+this.heart);
    }
}