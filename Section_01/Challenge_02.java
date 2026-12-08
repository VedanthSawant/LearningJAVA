//Display player name and position based on the score

package Section_01;

public class Challenge_02 {
    public static void main(String[] args){
        int PlayPos = calculateHighScorePosition(1500);
        displayHighScorePosition("Rahul", PlayPos);

        PlayPos = calculateHighScorePosition(700);
        displayHighScorePosition("Rahul", PlayPos);

        PlayPos = calculateHighScorePosition(200);
        displayHighScorePosition("Rahul", PlayPos);

        PlayPos = calculateHighScorePosition(50);
        displayHighScorePosition("Rahul", PlayPos);

    }
    public static void displayHighScorePosition(String PlayName, int PlayPos){
        System.out.println(PlayName + " managed to get into position " + PlayPos + " on the high score list");
    }

    public static int calculateHighScorePosition(int PlayScore){
        int position = 4;
        if(PlayScore >= 1000){
            position = 1;
        }else if(PlayScore >= 500){
            position = 2;
        }else if(PlayScore >= 100){
            position = 3;
        }
        return position;
    }
}
