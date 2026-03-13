
package event;

import java.util.Scanner;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;
import java.util.ArrayList;

import game.SaveManager;
import player.PlayerStats;
import event.Story;
import player.Player;
import user.UserManager;

import static java.lang.System.exit;

public class GeneralEvent extends Event {

    private List<Story> storyList;
    private SaveManager sv;
    private UserManager um;

    public GeneralEvent(Player player,SaveManager sv) {
        super(player);
        storyList = new ArrayList<>();
        this.sv=sv;
    }

    private void loadStories() {

        storyList.clear();
        try {
            String path = "src/grade/semester"+ player.getGrade() +"-"+ player.getSemester() +".txt";

            BufferedReader br =
                    new BufferedReader(new FileReader(path));

            String line;
            Story currentStory = null;
            //System.out.println("읽는파일" + path);

            while ((line = br.readLine()) != null) {

                if (line.startsWith("#story")) {

                    if (currentStory != null) {
                        storyList.add(currentStory);
                    }
                    currentStory = null;

                }
                else if (!line.startsWith("#choice") && currentStory == null) {

                    currentStory = new Story(line);
                }
                else if (line.startsWith("#choice")) {

                    String[] parts = line.split(" ", 4);

                    String statType = parts[1];
                    int amount = Integer.parseInt(parts[2]);
                    String message = parts[3];

                    Choice choice =
                            new Choice(message, statType, amount);

                    currentStory.addChoice(choice);
                }
            }

            if (currentStory != null) {
                storyList.add(currentStory);
            }

            br.close();

        } catch (IOException e) {
            System.out.println("파일읽기 실패");
            e.printStackTrace();
        }
    }

    //읽어온 파일을 프린트
    @Override
    protected void story() {

            loadStories();
            Scanner sc = new Scanner(System.in);

            for(int i=0; i<storyList.size();i++){
                Story story = storyList.get(i);
                System.out.println(story.getContent());
                List<Choice> choices = story.getChoices();

                for(int j=0; j<choices.size();j++){
                    System.out.println((j+1)+". "+choices.get(j).getMessage());
                }
                System.out.print("선택은? ");
                int input = sc.nextInt();

                boolean gameIng= applyChoice(story, input);
                if(!gameIng){
                    System.out.println("시스템이 종료됩니다.");
                   return;
                }
        }
    }


        private boolean applyChoice ( Story story, int input){

            List<Choice> choices = story.getChoices();

            if(input<1 || input>choices.size()){
                System.out.println("잘못된 선택입니다.");
                return true;
            }
            Choice choice = choices.get(input-1);
            if (choice.getStatType().equals("end")) {
                //저장되는 로직
                sv.saveUser(um);
                return false;
            }
            else {
                System.out.println(choice.getMessage());


                player.getStats().increaseStat(
                        choice.getStatType(),
                        choice.getAmount()
                );
                return true;
            }
        }
    }
