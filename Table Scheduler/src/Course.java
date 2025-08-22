/**
 *
 */

/**
 * @author lando
 *
 */
public class Course {

   

	final  private static int ASSIGNMENT_MAX = 100;
	final  private static int CLASS_TIME_MAX = 100;
	final  private static int MaxeventAtCourse = 150;
	
	private int courseID;
    private String courseName;
    private String creatorName;
    private int startDate;
    private int endDate;  
    private assignment assignment[];
    private classTime classTime[];




    public Course(int courseID, String courseName, String creatorName, int startDate, int endDate, assignment assignment[], classTime classTime[]) {
		
		this.courseID = courseID;
		this.courseName = courseName;
		this.creatorName = creatorName;
		this.startDate = startDate;
		this.endDate = endDate;
		this.assignment = assignment;
		this.classTime = classTime;
	}




	public static int getASSIGNMENT_MAX() {
		return ASSIGNMENT_MAX;
	}




	public static int getCLASS_TIME_MAX() {
		return CLASS_TIME_MAX;
	}




	public static int getMaxeventatcourse() {
		return MaxeventAtCourse;
	}






}
