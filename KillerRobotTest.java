package Summative;

import java.util.*;

import becker.robots.*;

public class KillerRobotTest extends GameRobot {

	public KillerRobotTest(int id, City c, int street, int avenue, Direction d, Arena arena, int energy, int speed,
			String type, int dodgeChance, int catchChance) {
		super(id, c, street, avenue, d, arena, energy, speed, type, dodgeChance, catchChance);
	}


	int sideLength = 5;
	int stepsInDirection = 0;
	int directionIndex = 0;

	int turnCount=0;

	public MoveStatus moveTurn(GameRecord[] robots, int i, Coordinates[] itemInfo) {

		MoveStatus status=null;


		turnCount++;
		int steps = 0;
		while (steps < 3) {
			if (stepsInDirection == sideLength) {
				// Turn right
				this.turnLeft();
				this.turnLeft();
				this.turnLeft();
				stepsInDirection = 0;
				directionIndex = (directionIndex + 1) % 4;
			}

			if (this.frontIsClear()) {
				this.move();
				stepsInDirection++;
				steps++;
			} else {
				break; // Stop if blocked
			}
		}

		if(turnCount==3) {
			status=new MoveStatus(3,1,"freeze");
		}

		if(turnCount==4) {
			status=new MoveStatus(3,2,"freeze");
		}
		return status; // Return move status
	}


}
