package event;

import java.util.ArrayList;
import java.util.List;
//story 마다 선택지 관리하는 구조
public class Story {

    private String content;
    private List<Choice> choices;

    public Story(String content){
        this.content = content;
        this.choices=new ArrayList<>();
    }

    public String getContent(){
        return content;
    }

    public List<Choice> getChoices(){
        return choices;
    }

    public void addChoice(Choice choice){
        choices.add(choice);
    }

}
