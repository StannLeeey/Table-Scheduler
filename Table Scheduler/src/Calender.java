/**
 *
 */

/**
 * @author lando
 *
 */
public class Calender {

	private final int MaxDAY = 365;
	private final int MaxEvent = 10;

	private String ownerName;

	private Event days[][] = new Event[MaxDAY][MaxEvent];

	public Calender(String ownerName) {
		this.ownerName = ownerName;

	}

	public int GET_currentNumEvent(int day) {

		int count;

		for (count = 0; days[day][count] != null && count <= days[day].length; count++);

		return count;
	}

	
	
	
	
}
