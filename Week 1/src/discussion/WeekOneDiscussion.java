package discussion;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class WeekOneDiscussion {
	
	public static void getInputNumber() throws NumberFormatException, IOException, ArithmeticException {
		BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
		int inputNumber = Integer.parseInt(reader.readLine());
		System.out.println(inputNumber);
		System.out.println(6/inputNumber);
		reader.close();
	}

	public static void main(String[] args) {
		BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
		try {
			
			int inputNumber = Integer.parseInt(reader.readLine());
			System.out.println(inputNumber);

			
		} catch (NumberFormatException e) {
			System.err.println("Invalid input for numeric conversion.");
			e.printStackTrace();
		} catch (IOException e) {
			System.err.println("Unable to read input.");
			e.printStackTrace();
		} finally {
			try {
				reader.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
			System.out.println("End of program.");
		}

	}

}
