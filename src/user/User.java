package user;
import player.Player;

public class User {

    //필드
    private String id;
    private String pw;
    //player 정보 가져오기
    private Player player;
    //기본 생성자
    public User(){}

    //생성자
    public User(String id, String pw){
        this.id=id;
        this.pw= pw;
    }
    //메서드
    public String getId(){return id;}
    public String getpw(){return pw;}
    public Player getPlayer(){return player;}
    public void setPlayer(Player player){
        this.player=player;
    };
}
