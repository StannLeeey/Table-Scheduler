/**
 *
 */

/**
 * @author lando
 *
 */

public class Event {

    private int eventID;                // creatorID, courseID, eventID contained within 9999 6 150 */
    private String eventName;
    private String creatorsName;
    private int startTime;
    private int endTime;
    private int date;                  // 1209, must extract

   /* private int alarm;       hours/mins alarm sounds before start     2nd phase*/


    public Event(int eventID, String eventName, String creatorsName,
                    int startTime, int endTime, int date){

        this.eventID = eventID;
        this.eventName = eventName;
        this.creatorsName = creatorsName;
        this.startTime = startTime;
        this.endTime = endTime;
        this.date = date;

    }
 
	public int getEventID() {
		return eventID;
	}

	public void setEventID(int eventID) {
		this.eventID = eventID;
	}

	public String getEventName() {
		return eventName;
	}

	public void setEventName(String eventName) {
		this.eventName = eventName;
	}

	public String getCreatorsName() {
		return creatorsName;
	}

	public void setCreatorsName(String creatorsName) {
		this.creatorsName = creatorsName;
	}

	public int getStartTime() {
		return startTime;
	}

	public void setStartTime(int startTime) {
		this.startTime = startTime;
	}

	public int getEndTime() {
		return endTime;
	}

	public void setEndTime(int endTime) {
		this.endTime = endTime;
	}

	public int getDate() {
		return date;
	}

	public void setDate(int date) {
		this.date = date;
	}


}
