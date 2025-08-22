import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

class helper {
	// ask user yes no question return boolean of that
	public static boolean ask_yes_no(Scanner reader, String info_meg) {

		String str;

		do {

			System.out.print(info_meg + " \n(yes/no):  ");
			str = reader.next();

		}

		while (!str.equals("yes") && !str.equals("no"));

		System.out.println();

		if (str.equals("yes"))
			return true;

		else
			return false;

	}

	// take either date or time int
	// spilt first two digits in splited[0]
	// spilt last two digits in splited[1]
	public static int[] spilt_num(int num) {
		int splited[] = new int[2]; // int[0] = first 2 digits int[1] = last 2 digits
		int left_pair = num % 1000; // last 2 digits
		int right_pair = num % 100; // first 2 digits

		splited[1] = right_pair;

		if (left_pair == num) { // number = 3 digits

			while (left_pair >= 10)
				left_pair = left_pair / 10;

			splited[0] = left_pair;

		} else {

			while (num >= 100)
				num = num / 10;

			splited[0] = num;

		}

		return splited;

	}

	// check if the startTime is later than endtIME
	public static boolean start_end_time_validity(int startTime, int endTime) {

		if (startTime < endTime)

			return true;

		System.out.println("\n        *************  START TIME IS LATER THEN END TIME  *************");
		return false;

	}

	// left_pair hour right_pair mins
	// splited[0] contains hour
	// splited[1] contains mins
	// check if the user in put time valid
	public static boolean time_validity(int[] splited) {
		int left_pair = splited[0];
		int right_pair = splited[1];

		if (left_pair > 23 || left_pair < 0)
			return false;

		if (right_pair > 59 || right_pair < 0)
			return false;

		return true;

	}

	// left_pair month right_pair day
	// splited[0] contains month
	// splited[1] contains day
	// check if the user in put date valid
	public static boolean date_validity(int splited[]) {

		int left_pair = splited[0];
		int right_pair = splited[1];

		if (left_pair > 12 || left_pair < 1)
			return false;

		if (right_pair > 31 || right_pair < 1)
			return false;

		if (left_pair == 2 && right_pair > 29)
			return false;

		return true;

	}

	// ask user if want to do action on class time or assignment
	public static boolean ask_classTime_or_assignment(Scanner reader, String str) {

		String input;

		do {

			System.out.println(" \n" + str + "  (class time or assignment)  ");
			System.out.println("\n------------------------------------------------------------------------");
			System.out.println("| Note: Only answer of \"class time\" or \"assignment\" would be accepted. |");
			System.out.println("------------------------------------------------------------------------\n");

			System.out.print("(class time or assignment):  ");
			input = read_str(reader);

		}

		while (!input.equals("class time") && !input.equals("assignment"));

		if (input.equals("assignment"))
			return true;

		else
			return false;

	}

	// ask a str and return it
	public static String ask_name(Scanner reader, String info_meg) {

		boolean confirm = false;
		String str = " ";

		do {
			System.out.println(info_meg);
			System.out.print("Name: ");

			str = read_str(reader);

			System.out.print("\nName: " + str);
			confirm = ask_yes_no(reader, "\n\nPlease confirm the Name.");

		}

		while (!confirm);

		return str;

	}

	// ask weight to user the return it
	public static int ask_weight(Scanner reader) {

		boolean confirm = false;
		int weight;

		do {

			System.out.println("\nWhat is the weight for the assignment");
			System.out.print("weight: ");
			weight = reader.nextInt();

			System.out.print("\nweight: " + weight);
			confirm = ask_yes_no(reader, "\n\nPlease confirm the weight.");

		}

		while (!confirm);

		return weight;

	}

	// display what user input and let user confirm
	public static void display_input(String string, int date, int startTime, int endTime, int weight) {

		System.out.println("\nEvent: " + string);

		if (startTime == endTime) {

			System.out.println("Due date: " + date);
			System.out.println("Due time: " + endTime);

		} else {

			System.out.println("Date: " + date);
			System.out.println("Start Time: " + startTime);
			System.out.println("endTime: " + endTime);

		}

		if (weight != 0) {
			System.out.println("weight: " + weight + '%');
		}

		System.out.println();
		return;

	}

	// check if the max Event reached
	public static boolean maxEventcheck(int event_num, int currentClasstime, int currentAssignment) {

		final int assignment_MAX = Course.getASSIGNMENT_MAX();
		final int classTime_MAX = Course.getCLASS_TIME_MAX();
		final int MaxeventAtCourse = Course.getMaxeventatcourse();

		return (currentClasstime + currentAssignment) >= MaxeventAtCourse && currentClasstime >= classTime_MAX
				&& currentAssignment >= assignment_MAX;

	}

	// for read.nextLine
	// detail: if just using read.nextLine
	// some bug will occur reading str better call this function
	public static String read_str(Scanner reader) {
		String str = "";

		str = reader.nextLine().trim();

		while (str.equals(""))

			str = reader.nextLine();

		return str;

	}

	public static int find_EMPTY_index(assignment assignment[], classTime classtime[], boolean is_assignment) {
		int index = 0;

		if (is_assignment)

			for (index = 0; assignment[index] != null; index++)
				;
		else

			for (index = 0; classtime[index] != null; index++)
				;

		return index;

	}

	public static int time_input(Scanner reader, String inputinfo) {

		int time = 0;
		int splited[];
		boolean valid = false;
		boolean num = false;

		do {
			System.out.println(inputinfo);
			System.out.println("\n------------------------------------------------------------------");
			System.out.println("| Note: input 4 digits number, first two as hour last two as mins |");
			System.out.println("------------------------------------------------------------------\n");
			System.out.print("Time: ");
			try {
				time = reader.nextInt();
				num = true;

				if (time <= 2359 && time >= 0000) {

					splited = helper.spilt_num(time);
					valid = helper.time_validity(splited);

				}
			} catch (Exception e) {
				reader.next();
				num = false;
			}
			if (!valid)
				System.out.println("\n        *************  INVALID INPUT  *************");

		} while (!valid || !num);

		return time;

	}

	public static int date_input(Scanner reader, String inputinfo) throws InputMismatchException {

		int date = 0;
		int splited[];
		boolean valid = false;
		boolean num = false;
		;

		do {

			System.out.println("\n" + inputinfo);
			System.out.println("\n------------------------------------------------------------------");
			System.out.println("| Note: input 4 digits number first two as month last two as day |");
			System.out.println("------------------------------------------------------------------\n");
			System.out.print("date: ");

			try {
				date = reader.nextInt();
				num = true;

				if (date <= 1231 && date >= 101) {

					splited = helper.spilt_num(date);
					valid = helper.date_validity(splited);

				}

			} catch (Exception e) {
				reader.next();
				num = false;
			}

			if (!valid)
				System.out.println("\n        *************  INVALID INPUT  *************");

		} while (!valid || !num);

		return date;
	}

	public static void display_course_event_list(assignment assignment[], classTime classTime[], String course_name,
			int course_id) {

		int index = 0;
		int count = 0;

		System.out.println("Course name: " + course_name);
		System.out.println("Course ID: " + course_id);
		System.out.println("\nAssignment\n");
		while (index != Course.getASSIGNMENT_MAX()) {

			if (assignment[index] != null) {

				System.out.println("\n#" + (index + 1) + "\n----------------------");
				System.out.println("\nEventID: " + assignment[index].getEventID());

				helper.display_input(assignment[index].getEventName(), assignment[index].getDate(),
						assignment[index].getStartTime(), assignment[index].getEndTime(),
						assignment[index].getWeight());

				System.out.println("----------------------\n");

				count++;
			}

			index++;

		}

		if (count == 0) {
			System.out.println("\n------------------------------------------------------------------");
			System.out.println("|************  NO ASSIGNMENT CONTAINS IN THIS COURSE  ************|");
			System.out.println("------------------------------------------------------------------\n");
		}

		count = 0;
		index = 0;

		System.out.println("\nClass Time\n");

		while (index != Course.getCLASS_TIME_MAX()) {

			if (classTime[index] != null) {

				System.out.println("\n#" + (index + 1) + "\n----------------------");
				System.out.println("\nEventID: " + classTime[index].getEventID());

				helper.display_input(classTime[index].getEventName(), classTime[index].getDate(),
						classTime[index].getStartTime(), classTime[index].getEndTime(), 0);

				System.out.println("----------------------\n");
				count++;
			}

			index++;

		}

		if (count == 0) {
			System.out.println("\n------------------------------------------------------------------");
			System.out.println("|************  NO CLASS TIME CONTAINS IN THIS COURSE  ************|");
			System.out.println("------------------------------------------------------------------\n");
		}

		System.out.println("\n\n\n                            DONE LIST \n\n");
		return;

	}

	public static int ask_Edit_Course_option(Scanner reader) {
		int input = 0;
		boolean valid = false;
		boolean num = false;

		do {

			System.out.println("1. Add event(s) to course");
			System.out.println("2. remove event information");
			System.out.println("0. Quit\n");
			System.out.println("Please type in a number to corresponding option to continue");

			try {
			input = reader.nextInt();
			num = true;
			if (input == 1 || input == 2 || input == 0)
				valid = true;
			}catch(Exception e) {
				
				reader.next();
				num = false;
			}
			
			if (!valid)
				System.out.println("               INVALID INPUT -- please try again\n");

		} while (!valid || !num);

		return input;

	}

}
