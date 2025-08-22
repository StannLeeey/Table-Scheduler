import java.util.Scanner;

/**
 *
 */

/**
 * @author lando
 *
 */
public class User {

	private final int Maxstudytime = 1000;
	private final int Maxcourse = 5;

	private int userID;
	private String name;
	private String password;
	private Calender calender;

	private String followedCoursesIDs[];
	private PriorityList priorityList;
	private Event studyTimes[] = new Event[Maxstudytime];
	private Course usersCourses[];

	private int current_studys_num = 0;
	private int current_events_hold = 0;
	private int current_courses_hold = 0;

	public User(int userID, String name, String password) {

		this.userID = userID;
		this.name = name;
		this.password = password;
		this.calender = new Calender(name);
		this.usersCourses = new Course [Maxcourse];

	}

	public void display() {
		int index = 0;

		while (index != Maxstudytime && studyTimes[index] != null) {
			System.out.println("\n#" + (index + 1) + "\n----------------------");
			System.out.println("\nEventID: " + studyTimes[index].getEventID());

			helper.display_input(studyTimes[index].getEventName(), studyTimes[index].getDate(),
					studyTimes[index].getStartTime(), studyTimes[index].getEndTime(), 0);
			System.out.println("----------------------\n");
			index++;

		}
		System.out.println("\n\n DONE LIST \n\n");
		return;

	}

	public boolean createCourse(Scanner reader) {

		int index;

		if (current_courses_hold >= Maxcourse) {
			System.out.println("Courses has reach to limit");
			return false;
		}

		for (index = 0; usersCourses[index] != null; index++);

		if ((usersCourses[index] = request_user_input_C(reader)) != null) 
			return true;

		

		return false;

	}

	private Course request_user_input_C(Scanner reader) {
	
		Event assignment_list[] = new assignment[Course.getASSIGNMENT_MAX()];
		Event classTime_list[] = new classTime[Course.getCLASS_TIME_MAX()];
		
		int currentClasstime = 0;
		int currentAssignment = 0;
		int current_event_num = 0;
		
		int startDate = 0;
		int endDate = 0;
		
		String Course_name = "";

		boolean confirm = false;
		boolean cancel_action = false;
		boolean at_first = true;
		boolean keep_adding = true;
		boolean valid_time = false;
		boolean assignment;
		
		Course temp = null;
		
		while (!confirm && !cancel_action) {
			
			
			if (helper.maxEventcheck(current_event_num, currentClasstime, currentAssignment))

				System.out.println("Events contains in the Course has reached to limit" + " going back to main menu.");

			else if (!at_first)

				keep_adding = helper.ask_yes_no(reader, "Add more event to the course? ");

			else {
				at_first = false;
				
				Course_name = helper.ask_name(reader, "Please Enter the course name.");
				
				while (!valid_time) {
					
					startDate = date_input(reader, "\nWhat date does course time start?");

					endDate = date_input(reader, "\nWhat date does course time end?");

					valid_time = helper.start_end_time_validity(startDate, endDate);
				}
				
			}			
			
			

			if (keep_adding) {
				
				
				assignment = helper.ask_classTime_or_assignment(reader);
				
				
				if (assignment && (  (  assignment_list[currentAssignment] = make_single_event(reader, Course_name, assignment)  ) != null ) ) {

						currentAssignment++;

				}else if (!assignment && (  (  classTime_list[currentClasstime] = make_single_event(reader, Course_name, assignment)  ) != null ) ){

						currentClasstime++;
				}
				

			} else {
		
				display_course_event_list((assignment[])assignment_list, (classTime[]) classTime_list, Course_name);
				
				confirm = helper.ask_yes_no(reader, "\nPlease confirm the info of the Course.");

				if (!confirm)
					cancel_action = helper.ask_yes_no(reader, "\nDo you want to stop adding study time?");
				
			}
			
			
			if (!cancel_action)

				temp = new Course (++current_courses_hold, Course_name, this.name, startDate, endDate, (assignment[])assignment_list, (classTime[]) classTime_list);
			
			
	}
		return temp;
}
	private void display_course_event_list(assignment assignment[], classTime classTime[], String course_name) {

		int index = 0;

		System.out.println(course_name);
		System.out.println("\n\n\nAssignment\n");
		while (index != Course.getASSIGNMENT_MAX() && assignment[index] != null) {

			System.out.println("\n#" + (index + 1) + "\n----------------------");
			System.out.println("\nEventID: " + assignment[index].getEventID());

			helper.display_input(assignment[index].getEventName(), assignment[index].getDate(),
					assignment[index].getStartTime(), assignment[index].getEndTime(), assignment[index].getWeight());

			System.out.println("----------------------\n");
			index++;

		}
		
		index = 0;
		System.out.println("\n\n\nClass Time\n");
		
		while (index != Course.getCLASS_TIME_MAX() && classTime[index] != null) {

			System.out.println("\n#" + (index + 1) + "\n----------------------");
			System.out.println("\nEventID: " + classTime[index].getEventID());

			helper.display_input(classTime[index].getEventName(), classTime[index].getDate(),
					classTime[index].getStartTime(), classTime[index].getEndTime(), 0);

			System.out.println("----------------------\n");
			index++;

		}
		
		System.out.println("\n\n DONE LIST \n\n");
		return;

	}

	private Event make_single_event(Scanner reader, String Course_name, boolean assignment) {

		boolean confirm = false;
		boolean valid_time = false;
		boolean cancel_action = false;

		int startTime = 0;
		int endTime = 0;
		int date = 0;
		int weight = 0;

		String Event_name = "";

		Event temp = null;

		while (!confirm && !cancel_action) {

			Event_name = helper.ask_name(reader, "\nPlease Enter the Event name.");

			

			if (assignment) {
				
					date = date_input(reader, "\nPlease enter the due date of the assignment");
				
					startTime = (endTime = time_input(reader, "\nWhat time does the assignment due?"));

					weight = helper.ask_weight(reader);
					
					
			} else {
			
					date = date_input(reader, "\nPlease enter the date of the class");
				
					valid_time = false;
					
					while (!valid_time) {
						
						startTime = time_input(reader, "\nWhat time does class time start?");

						endTime = time_input(reader, "\nWhat time does class time end?");

						valid_time = helper.start_end_time_validity(startTime, endTime);
					}
			}

		
			helper.display_input(Event_name, date, startTime, endTime, weight);

			confirm = helper.ask_yes_no(reader, "\n Please confirm the info of the event.");

			if (!confirm)
				cancel_action = helper.ask_yes_no(reader, "\nDo you want to cancel this event?");

		}

		if (!cancel_action && assignment)

			temp = new assignment(++current_events_hold, Event_name, this.name, Course_name, startTime, endTime, date,
					weight);

		else if (!cancel_action && !assignment)

			temp = new classTime(++current_events_hold, Event_name, this.name, Course_name, startTime, endTime, date);

		return temp;

	}

	public boolean add_study_time(Scanner reader) {

		int index;

		if (current_studys_num >= Maxstudytime) {
			System.out.println("Study time has reached to limit");
			return false;
		}

		for (index = 0; studyTimes[index] != null; index++)
			;

		if ((studyTimes[index] = request_user_input_S(reader)) != null) {

			current_studys_num++;
			return true;

		}

		return false;
	}

	public boolean remove_studyTime(Scanner reader) {

		int input;
		int index;

		this.display();
		System.out.println("Enter the Event ID to be removed");

		input = reader.nextInt();

		index = search_studyTime(input);

		if (index != -1) {

			studyTimes[index] = null;
			current_studys_num--;
			System.out.println("\n        *************  The Study time is removed *************");
			return true;
		}

		System.out.println("\n        *************  The STUDY TIME IS NOT FOUND  *************");
		return false;

	}

	public boolean modify_studyTime(Scanner reader) {

		int input;
		int index;
		studyTime temp;

		this.display();
		System.out.println("Enter the Event ID to be modified");

		input = reader.nextInt();

		index = search_studyTime(input);

		if (index != -1) {

			if ((temp = request_user_input_S(reader)) != null) {

				studyTimes[index] = temp;
				temp.setEventID(--current_events_hold);
				System.out.println("\n        *************  The Study time is modified *************");
				return true;

			} else {

				System.out.println("\n        *************  Modified progress has been canceled *************");
				return false;
			}

		}

		System.out.println("\n        *************  The STUDY TIME IS NOT FOUND  *************");
		return false;

	}

	private int search_studyTime(int input) {

		int index = 0;

		while (index != Maxstudytime && studyTimes[index] != null) {

			if (studyTimes[index] != null && studyTimes[index].getEventID() == input)
				return index;

			index++;
		}

		return -1;
	}

	private studyTime request_user_input_S(Scanner reader) {

		int startTime = 0;
		int endTime = 0;
		int date = 0;
		studyTime temp = null;

		boolean confirm = false;
		boolean valid_time = false;
		boolean cancel_action = false;

		while (!confirm && !cancel_action) {

			date = date_input(reader, "Which date for the study time? ");

			valid_time = false;

			while (!valid_time) {

				startTime = time_input(reader, "What time does study time start?");

				endTime = time_input(reader, "What time does study time end?");

				valid_time = helper.start_end_time_validity(startTime, endTime);
			}

			helper.display_input("Study time", date, startTime, endTime, 0);

			confirm = helper.ask_yes_no(reader, "\n Please confirm the info of the event.");

			if (!confirm)
				cancel_action = helper.ask_yes_no(reader, "\nDo you want to stop adding study time?");

		}

		if (!cancel_action)

			temp = new studyTime(++current_events_hold, "StudyTime", this.name, startTime, endTime, date);

		return temp;

	}

	private int date_input(Scanner reader, String inputinfo) {

		int date;
		int splited[];
		boolean valid = false;

		do {

			System.out.println("\n" + inputinfo);
			System.out.println("\n------------------------------------------------------------------");
			System.out.println("| Note: input 4 digits number first two as month last two as day |");
			System.out.println("------------------------------------------------------------------\n");
			System.out.print("date: ");

			date = reader.nextInt();

			if (date <= 1231 && date >= 101) {

				splited = helper.spilt_num(date);
				valid = helper.date_validity(splited);

			}

			if (!valid)
				System.out.println("\n        *************  INVALID INPUT  *************");

		} while (!valid);

		return date;

	}

	private int time_input(Scanner reader, String inputinfo) {

		int time;
		int splited[];
		boolean valid = false;

		do {
			System.out.println(inputinfo);
			System.out.println("\n------------------------------------------------------------------");
			System.out.println("| Note: input 4 digits number, first two as hour last two as mins |");
			System.out.println("------------------------------------------------------------------\n");
			System.out.print("Time: ");
			time = reader.nextInt();

			if (time <= 2359 && time >= 0000) {

				splited = helper.spilt_num(time);
				valid = helper.time_validity(splited);

			}

			if (!valid)
				System.out.println("\n        *************  INVALID INPUT  *************");

		} while (!valid);

		return time;

	}

}
