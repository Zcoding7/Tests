public class Game
{
    private Level levelOne;
    private Level levelTwo;
    private Level levelThree;
    private boolean bonusGame;

    public Game (){
        this(false);
    }

    public Game(boolean isBonus){
        this.levelOne = new Level();
        this.levelTwo = new Level();
        this.levelThree = new Level();
        this.bonusGame = isBonus;
    }

    public boolean isBonus(){
        return bonusGame;
    }

    public void play(){
        levelOne.simulate();
        levelTwo.simulate();
        levelThree.simulate();
    }

    public int getScore(){
        int score = 0;

        if(levelOne.goalReached()){
            score += levelOne.getPoints();
        }

        if(levelOne.goalReached() && levelTwo.goalReached()){
            score += levelTwo.getPoints();
        }

        if(levelOne.goalReached() && levelTwo.goalReached() && levelThree.goalReached()){
            score += levelThree.getPoints();
        }

        if(isBonus()){
            score *= 3;
        }

        return score;
    }

    public int playManyTimes (int num){
        if(num <= 0) throw new IllegalArgumentException("num must be > 0");

        int best = Integer.MIN_VALUE;
        for(int i=0;i<num;i++){
            play();
            int s = getScore();
            if(s > best) best = s;
        }
        return best;
    }

    // Demonstration entry point
    public static void main(String[] args) {
        Game g = new Game();
        g.play();
        System.out.println("score: " + g.getScore());
        System.out.println("best of 5: " + g.playManyTimes(5));
    }
}
