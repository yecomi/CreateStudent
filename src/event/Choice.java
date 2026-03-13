package event;

public class Choice {

    private String message;
    private String statType;
    private int amount;

    public Choice(String message, String statType, int amount){
        this.message = message;
        this.statType=statType;
        this.amount = amount;
    }

    public String getMessage(){
        return message;
    }

    public String getStatType(){
        return statType;
    }

    public int getAmount(){
        return amount;
    }


}
