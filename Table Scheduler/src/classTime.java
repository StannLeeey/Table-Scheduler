/**
 *
 */

/**
 * @author lando
 *
 */
public class classTime extends Event {

    String parentCourseName;


    public classTime(int eventID, String eventName, String creatorName, String parentCourseName, int startTime, int endTime, int date){

        super(eventID, eventName, creatorName,
               startTime, endTime, date);

        this.parentCourseName = parentCourseName;
    }

}