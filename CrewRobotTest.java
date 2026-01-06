package Summative;

import becker.robots.City;
import becker.robots.Direction;

public class CrewRobotTest extends GameRobot{
	
	public CrewRobotTest(int id, City c, int street, int avenue, Direction d, Arena arena, int energy, int speed,
			String type, int dodgingAbility, int catchAbility) {
		super(id, c, street, avenue, d, arena, energy, speed, type, dodgingAbility, catchAbility);

	}

	public MoveStatus moveTurn(GameRecord[] robots, int i, Coordinates[] itemCoordinates) {
		
		this.turnLeft();

		return new MoveStatus(-1, -1, " ");
	}

}
