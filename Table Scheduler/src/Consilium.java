import java.util.Scanner;

/**
 *
 */

/**
 * @author lando
 *
 */
public class Consilium {

	public static void main(String[] args) {
		Scanner reader = new Scanner(System.in);
		User user = new User(1, "john", "asdasd");

		user.createCourse(reader);
		return;
	}

}
