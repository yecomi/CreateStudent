package event;

import event.EventManager;
import game.GameManager;
import game.GradeRule;
import player.Player;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

public class Exam {

    private Player player;
    private Map<String, List<String>> examMap = new HashMap<>();
    private GradeRule gradeRule;
    private String examKey="";
    private String selectedExamKey="";

    public Exam(GradeRule gradeRule, Player player) {
        this.gradeRule = gradeRule;
        this.player = player;
    }

    public void loadExams() {

        String path = "src/grade/exam.txt";

        try {
            BufferedReader br =
                    new BufferedReader(new FileReader(path));

            String line;
            String targetKey = gradeRule.loadExamKey(); // 예: "INT"

            boolean isTargetSection = false;

            while ((line = br.readLine()) != null) {

                line = line.trim();

                if (line.startsWith("#exam")) {

                    examKey = line.substring(5).trim();

                    if (examKey.equals(targetKey)) {
                        isTargetSection = true;
                        selectedExamKey=examKey;
                        continue; // 태그 줄은 출력 안 하고 다음 줄로
                    } else {
                        isTargetSection = false;
                    }
                }
                else if (isTargetSection) {
                    System.out.println(line);
                }
            }

            br.close();

        } catch (IOException e) {
            System.out.println("시험 파일 읽기 실패");
            e.printStackTrace();
        }
    }
    public boolean runExam(){
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();
        return loadResult(selectedExamKey,input);
    }

    public boolean loadResult(String examKey, String input) {

        String path = "src/grade/result.txt";

        try {
            BufferedReader br =
                    new BufferedReader(new FileReader(path));

            String line;

            while ((line = br.readLine()) != null) {

                line = line.trim();

                if (line.startsWith("#result")) {

                    String[] parts = line.split(" ");//공백을 기준으로 두겠다!!

                    String fullKey = parts[0];   // "#resultINT"
                    String answer = parts[1];    // "999"

                    String key = fullKey.substring(7); // "INT"

                    if (key.equals(examKey)) {
                        br.close();
                        return input.equals(answer);
                    }
                }
            }

            br.close();

        } catch (IOException e) {
            System.out.println("파일읽기실패");
            e.printStackTrace();
        }

        return false;
    }
}