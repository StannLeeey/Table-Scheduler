/**
 *
 */

/**
 * @author lando
 *
 */

public class assignment extends Event {

    String parentCourseName;
    int weight;

    public assignment(int eventID, String eventName, String creatorName, String parentCourseName,
            int startTime, int endTime, int date, int weight){

        super(eventID, eventName, creatorName,
               startTime, endTime, date);

        this.parentCourseName = parentCourseName;
        this.weight = weight;
    }

	public int getWeight() {
		return weight;
	}

	
}