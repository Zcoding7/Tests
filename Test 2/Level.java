public class Level
{
	private boolean reached;
	private int points;

	public Level() {
		this(false, 0);
	}

	public Level(boolean reached, int points) {
		this.reached = reached;
		this.points = points;
	}

	public boolean goalReached() {
		return reached;
	}

	public int getPoints() {
		return points;
	}

	public void setGoalReached(boolean r) { this.reached = r; }
	public void setPoints(int p) { this.points = p; }

	public void simulate() {
		this.reached = Math.random() < 0.5;
		this.points = (int) (Math.random() * 101);
	}

	public static void main(String[] args) {
		Level lvl = new Level();
		lvl.simulate();
		System.out.println("goalReached: " + lvl.goalReached());
		System.out.println("points: " + lvl.getPoints());
	}
}
